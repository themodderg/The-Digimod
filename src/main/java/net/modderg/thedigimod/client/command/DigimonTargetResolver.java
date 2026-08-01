package net.modderg.thedigimod.client.command;

import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import net.modderg.thedigimod.client.gui.CommandRadiusSlider;
import net.modderg.thedigimod.server.entity.DigimonEntity;

import java.util.Collections;
import java.util.List;

/**
 * Client-side helper that decides which owned {@link DigimonEntity}(s) a shortcut
 * command should target. Logic (per design spec):
 *
 * <ol>
 *   <li>If the player is looking at an owned {@link DigimonEntity} → that one only.</li>
 *   <li>Otherwise → every owned digimon inside {@link #fallbackRadius()} blocks.</li>
 *   <li>If neither yields a match → empty list (caller should no-op / play a soft cue).</li>
 * </ol>
 *
 * The resolver never touches the server — it works off the client-side level.
 * It's still not free (it's an AABB entity scan), so only call it when a
 * command is actually about to fire, never on a per-frame/per-tick basis —
 * see {@link CommandTargetHudOverlay}, which deliberately does NOT call this.
 */
@OnlyIn(Dist.CLIENT)
public final class DigimonTargetResolver {

    /**
     * Radius (in blocks) used for the "all owned digimon nearby" fallback.
     * Player-configurable via the slider in the digivice command GUI — see
     * {@link CommandRadiusSlider}. Not a constant: read fresh each call so a
     * mid-session slider change (or render-distance change) takes effect
     * immediately.
     */
    public static double fallbackRadius() {
        return CommandRadiusSlider.currentRadius();
    }

    private DigimonTargetResolver() {}

    /** Result of a target resolution. Immutable, cheap to pass around. */
    public static final class Result {
        public final List<DigimonEntity> targets;
        /** True when the player was directly looking at one of the returned digimon. */
        public final boolean lookedAt;

        private Result(List<DigimonEntity> targets, boolean lookedAt) {
            this.targets = targets;
            this.lookedAt = lookedAt;
        }

        public boolean isEmpty() { return targets.isEmpty(); }
        public int size() { return targets.size(); }

        public static final Result EMPTY = new Result(Collections.emptyList(), false);
    }

    /** Convenience: resolve for the current local player. */
    public static Result resolve() {
        Minecraft mc = Minecraft.getInstance();
        if (mc.player == null || mc.level == null) return Result.EMPTY;
        return resolve(mc.player, mc.level);
    }

    public static Result resolve(Player player, Level level) {
        // 1. Direct look-at wins. Uses our own long-range raycast, not
        // Minecraft#hitResult — that one is capped at vanilla's block/entity
        // interaction reach (a handful of blocks in survival), which made
        // "aim at your digimon and press Ctrl+N" only work at melee range.
        // See EntityAimUtil for why.
        LivingEntity aimed = EntityAimUtil.rayPickLivingEntity(player, EntityAimUtil.DEFAULT_AIM_RANGE,
                e -> e instanceof DigimonEntity d && d.isOwnedBy(player) && d.isAlive());
        if (aimed instanceof DigimonEntity looked) {
            return new Result(Collections.singletonList(looked), true);
        }

        // 2. Fallback: every owned digimon in radius.
        AABB box = player.getBoundingBox().inflate(fallbackRadius());
        List<DigimonEntity> owned = level.getEntitiesOfClass(
                DigimonEntity.class,
                box,
                d -> d.isAlive() && d.isOwnedBy(player)
        );
        if (owned.isEmpty()) return Result.EMPTY;
        return new Result(owned, false);
    }
}

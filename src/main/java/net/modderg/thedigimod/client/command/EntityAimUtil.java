package net.modderg.thedigimod.client.command;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.ProjectileUtil;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;

import java.util.function.Predicate;

/**
 * Long-range "what is the player looking at" raycast, shared by every
 * digivice command that needs to resolve a specific aimed-at entity.
 *
 * <p>{@code Minecraft#hitResult} (vanilla's own crosshair pick) is NOT usable
 * for this — it's capped at the player's block/entity interaction reach
 * (a handful of blocks in survival), which made every "aim at a mob/your
 * digimon and press Ctrl+N" shortcut only work at melee range. This does its
 * own raycast out to an arbitrary distance, still stopping at the first
 * block in the way (so you can't aim through terrain), same as vanilla's
 * pick just much farther.</p>
 */
public final class EntityAimUtil {

    /** Default pick distance for digivice command shortcuts. */
    public static final double DEFAULT_AIM_RANGE = 200.0D;

    private EntityAimUtil() {}

    public static LivingEntity rayPickLivingEntity(Player player, double range, Predicate<Entity> filter) {
        Level level = player.level();

        Vec3 eyePos = player.getEyePosition(1.0F);
        Vec3 viewVec = player.getViewVector(1.0F);
        Vec3 farPos = eyePos.add(viewVec.scale(range));

        // Cap the ray at the nearest block in the way, same as vanilla's own
        // crosshair pick, just over a much longer distance.
        BlockHitResult blockHit = level.clip(new ClipContext(eyePos, farPos,
                ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, player));
        Vec3 endPos = blockHit.getType() == HitResult.Type.MISS ? farPos : blockHit.getLocation();

        AABB searchBox = player.getBoundingBox().expandTowards(viewVec.scale(range)).inflate(1.0D);

        EntityHitResult entityHit = ProjectileUtil.getEntityHitResult(player, eyePos, endPos, searchBox,
                filter, eyePos.distanceToSqr(endPos));

        return entityHit != null && entityHit.getEntity() instanceof LivingEntity le ? le : null;
    }
}

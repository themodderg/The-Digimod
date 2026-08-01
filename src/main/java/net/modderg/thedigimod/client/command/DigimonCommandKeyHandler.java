package net.modderg.thedigimod.client.command;

import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.network.chat.Component;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.InputEvent;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.modderg.thedigimod.TheDigiMod;
import net.modderg.thedigimod.client.gui.KeyBindings;
import net.modderg.thedigimod.client.packet.CToSAttackCommandPacket;
import net.modderg.thedigimod.client.packet.CToSEatCommandPacket;
import net.modderg.thedigimod.client.packet.CToSFlyCommandPacket;
import net.modderg.thedigimod.client.packet.CToSSitCommandPacket;
import net.modderg.thedigimod.client.packet.CToSStandCommandPacket;
import net.modderg.thedigimod.client.packet.CToSTpCommandPacket;
import net.modderg.thedigimod.client.packet.CToSWanderCommandPacket;
import net.modderg.thedigimod.client.packet.CToSWorkCommandPacket;
import net.modderg.thedigimod.server.entity.DigimonEntity;
import net.modderg.thedigimod.server.item.TDItemsDigivices;
import net.modderg.thedigimod.server.packet.PacketInit;
import net.modderg.thedigimod.server.sound.DigiSounds;
import org.lwjgl.glfw.GLFW;
import org.slf4j.Logger;
import com.mojang.logging.LogUtils;

import java.util.List;

/**
 * Global keyboard handler for the Digivice command shortcuts (Ctrl + 1..0, -).
 *
 * <h3>Timing model — verified against the Forge 1.20.1 patch</h3>
 *
 * <p>Forge patches {@code KeyboardHandler.keyPress} to fire
 * {@link InputEvent.Key} at the <em>very end</em> of the method, AFTER
 * vanilla's own hotbar-slot switch has already flipped
 * {@code player.getInventory().selected} for keys 1..9. This has two
 * consequences we must design around:</p>
 *
 * <ul>
 *   <li>By the time our handler runs, {@code mc.player.getMainHandItem()}
 *       returns the item at the <em>new</em> slot — not the Digivice. So
 *       we cannot check "is the player holding a Digivice" naively; we
 *       have to look at the item stored in the slot that was selected
 *       <em>before</em> the swap. That's {@link #wasHoldingDigivice}.</li>
 *   <li>We can simply write {@code selected = stableSelectedSlot} inline
 *       and vanilla has no chance to fight back, since it already ran.
 *       No pending flags, no render-tick sweeps, no next-tick deferral.</li>
 * </ul>
 *
 * <p>{@code KeyMapping.consumeClick()} is NOT used — Forge's
 * {@code KeyMapping.click(...)} increments click counts for bare-key
 * presses too (no modifier filter in the click path), so a naive
 * consumeClick loop would fire our commands even without Ctrl held. The
 * only authoritative modifier signal is
 * {@code InputEvent.Key.getModifiers()}.</p>
 */
@Mod.EventBusSubscriber(modid = TheDigiMod.MOD_ID, value = Dist.CLIENT)
public class DigimonCommandKeyHandler {

    private static final Logger LOGGER = LogUtils.getLogger();

    static {
        LOGGER.info("[digimod-kb] DigimonCommandKeyHandler class loaded and static init running");
    }

    /**
     * The slot {@code player.getInventory().selected} held at the end of the
     * previous tick — i.e. before vanilla's Ctrl+N-hotbar swap could
     * possibly have flipped it. Used to (a) figure out whether the player
     * WAS holding a Digivice pre-swap and (b) restore that slot after.
     */
    private static int stableSelectedSlot = -1;

    /**
     * One flag per vanilla hotbar slot. Set to true by {@link #onKeyInput}
     * whenever we accepted a Ctrl+N (and only for the N we handled). The
     * next {@link TickEvent.ClientTickEvent} {@code START} then drains
     * that specific {@code keyHotbarSlots[i].consumeClick()} counter
     * BEFORE {@code Minecraft.tick()} reads it, so the vanilla hotbar
     * swap doesn't fire. Bare "1..9" presses never set the flag, so
     * plain-key hotbar shortcuts keep working.
     */
    private static final boolean[] pendingHotbarDrain = new boolean[9];

    @SubscribeEvent
    public static void onClientTick(TickEvent.ClientTickEvent event) {
        Minecraft mc = Minecraft.getInstance();
        if (mc.player == null || mc.level == null) return;

        if (event.phase == TickEvent.Phase.START) {
            // Drain ONLY the specific hotbar slot(s) our onKeyInput handler
            // marked. This runs before Minecraft.tick()'s hotbar
            // consumeClick loop, so vanilla sees clickCount==0 and skips
            // the swap. Bare "1..9" presses never mark anything and keep
            // working normally.
            for (int i = 0; i < 9; i++) {
                if (pendingHotbarDrain[i]) {
                    int drained = 0;
                    while (mc.options.keyHotbarSlots[i].consumeClick()) drained++;
                    pendingHotbarDrain[i] = false;
                    LOGGER.info("[digimod-kb] tick-START drained slot={} count={}", i, drained);
                }
            }
            return;
        }

        if (event.phase != TickEvent.Phase.END) return;

        stableSelectedSlot = mc.player.getInventory().selected;

        // Drain leaked KeyMapping click counts on OUR command keys too.
        for (KeyMapping k : KeyBindings.COMMAND_KEYS) {
            //noinspection StatementWithEmptyBody
            while (k.consumeClick()) { /* discard */ }
        }
    }

    @SubscribeEvent
    public static void onKeyInput(InputEvent.Key event) {
        // RAW-LOG every event, no filtering, to prove what Forge delivers.
        LOGGER.info("[digimod-kb] RAW event: key={} scan={} action={} mods={}",
                event.getKey(), event.getScanCode(), event.getAction(), event.getModifiers());

        if (event.getAction() != GLFW.GLFW_PRESS) return;

        boolean hasCtrl = (event.getModifiers() & GLFW.GLFW_MOD_CONTROL) != 0;

        // Authoritative modifier read from the GLFW event.
        if (!hasCtrl) return;

        Minecraft mc = Minecraft.getInstance();
        if (mc.player == null || mc.level == null) {
            LOGGER.info("[digimod-kb] BAIL: player or level null");
            return;
        }

        // Screens own their own hotkey semantics.
        if (mc.screen != null) {
            LOGGER.info("[digimod-kb] BAIL: screen open: " + mc.screen.getClass().getSimpleName());
            return;
        }

        // Pre-swap Digivice check: vanilla has ALREADY moved player.selected
        // by the time we run, so a plain isHoldingDigivice(mc) would miss
        // the mainhand case.
        boolean was = wasHoldingDigivice(mc);
        LOGGER.info("[digimod-kb] wasHoldingDigivice=" + was
                + " stableSlot=" + stableSelectedSlot
                + " selectedNow=" + mc.player.getInventory().selected
                + " mainhand=" + mc.player.getMainHandItem()
                + " offhand=" + mc.player.getOffhandItem());
        if (!was) return;

        KeyMapping matched = null;
        for (KeyMapping k : KeyBindings.COMMAND_KEYS) {
            LOGGER.info("[digimod-kb] compare " + k.getName()
                    + " bound to key=" + k.getKey().getValue()
                    + " vs event.getKey()=" + event.getKey());
            if (k.getKey().getValue() == event.getKey()) {
                matched = k;
                break;
            }
        }
        if (matched == null) {
            LOGGER.info("[digimod-kb] BAIL: no COMMAND_KEYS matched");
            return;
        }
        LOGGER.info("[digimod-kb] MATCHED " + matched.getName() + " — firing command");

        fireCommandGlobal(matched, mc.player);

        // Mark the corresponding vanilla hotbar slot for drain on the
        // next TickEvent.START, BEFORE Minecraft.tick() reads the click
        // counter. This is where the swap gets prevented — vanilla's
        // Ctrl+N does still increment keyHotbarSlots[N-1].clickCount
        // (KeyMappingLookup's filter doesn't stop it in practice), and
        // Minecraft.tick() then calls consumeClick() to fire the swap.
        // Draining first means it sees 0 and skips.
        int key = event.getKey();
        if (key >= GLFW.GLFW_KEY_1 && key <= GLFW.GLFW_KEY_9) {
            int slotIdx = key - GLFW.GLFW_KEY_1;
            pendingHotbarDrain[slotIdx] = true;
            LOGGER.info("[digimod-kb] marked hotbar slot {} for drain", slotIdx);
        }
    }

    // ---------------------------------------------------------------
    // Firing.
    // ---------------------------------------------------------------

    private static void fireCommandGlobal(KeyMapping matched, LocalPlayer player) {
        // CMD_ATTACK is not a per-digimon command like the rest — the packet
        // it sends (CToSAttackCommandPacket) takes the ID of the ENEMY to
        // attack, and the server fans that out to every owned digimon nearby.
        // Sending our own digimons' IDs here (like the generic loop below
        // does for every other command) makes the server target a friendly,
        // owned entity, which DigimonEntity#setTarget silently no-ops.
        if (matched == KeyBindings.CMD_ATTACK) {
            LivingEntity enemy = resolveAttackTarget(player);
            if (enemy == null) {
                playNoTargetFeedback(player);
                return;
            }
            PacketInit.sendToServer(new CToSAttackCommandPacket(enemy.getId()));
            playFeedback(player, overlayFor(matched), 1, true);
            return;
        }

        DigimonTargetResolver.Result targets = DigimonTargetResolver.resolve();
        if (targets.isEmpty()) {
            playNoTargetFeedback(player);
            return;
        }

        for (DigimonEntity d : targets.targets) fireForSingleTarget(matched, d);
        playFeedback(player, overlayFor(matched), targets.size(), targets.lookedAt);
    }

    /**
     * Resolves the enemy for the attack shortcut: whatever hostile entity the
     * player is directly looking at, out to
     * {@link EntityAimUtil#DEFAULT_AIM_RANGE} blocks (occluded by terrain,
     * like vanilla's own pick does — just much farther). Unlike every other
     * shortcut, this one has NO "nearest in radius" fallback — attack must
     * never hand your digimon aggro on something you didn't actually aim at.
     * Never returns an owned Digimon or the player's own entity.
     */
    private static LivingEntity resolveAttackTarget(LocalPlayer player) {
        return EntityAimUtil.rayPickLivingEntity(player, EntityAimUtil.DEFAULT_AIM_RANGE,
                e -> e instanceof LivingEntity le
                        && le.isAlive()
                        && !(le instanceof DigimonEntity d && d.isOwnedBy(player))
                        && le != player);
    }

    /**
     * Feedback for the "nothing to command" case — no owned Digimon in range
     * (or, for attack, no hostile nearby / looked at). Without this the
     * shortcut silently no-ops, which is indistinguishable from the keybind
     * simply not firing at all.
     */
    private static void playNoTargetFeedback(LocalPlayer player) {
        Minecraft.getInstance().gui.setOverlayMessage(Component.literal("no digimon nearby"), false);
        player.playNotifySound(DigiSounds.COMMAND_SOUND.get(), SoundSource.PLAYERS, 0.25F, 0.6F);
    }

    private static void playFeedback(LocalPlayer player, String overlayMsg, int count, boolean lookedAt) {
        if (overlayMsg != null) {
            String suffix = lookedAt ? "" : " (x" + count + ")";
            Minecraft.getInstance().gui.setOverlayMessage(Component.literal(overlayMsg + suffix), false);
        }
        player.playNotifySound(DigiSounds.COMMAND_SOUND.get(), SoundSource.PLAYERS, 0.25F, 1.0F);
    }

    private static String overlayFor(KeyMapping k) {
        if (k == KeyBindings.CMD_ATTACK)    return "attack!";
        if (k == KeyBindings.CMD_SIT)       return "sit!";
        if (k == KeyBindings.CMD_FOLLOW)    return "follow me!";
        if (k == KeyBindings.CMD_TELEPORT)  return "come here!";
        if (k == KeyBindings.CMD_WANDER)    return "you can wander";
        if (k == KeyBindings.CMD_FLY)       return "fly!";
        if (k == KeyBindings.CMD_EAT)       return "take some food";
        if (k == KeyBindings.CMD_WORK)      return "go work!";
        return null;
    }

    public static void fireForSingleTarget(KeyMapping matched, DigimonEntity target) {
        if (target == null) return;
        int id = target.getId();
        if      (matched == KeyBindings.CMD_ATTACK)    PacketInit.sendToServer(new CToSAttackCommandPacket(id));
        else if (matched == KeyBindings.CMD_SIT)       PacketInit.sendToServer(new CToSSitCommandPacket(id));
        else if (matched == KeyBindings.CMD_FOLLOW)    PacketInit.sendToServer(new CToSStandCommandPacket(id));
        else if (matched == KeyBindings.CMD_TELEPORT)  PacketInit.sendToServer(new CToSTpCommandPacket(id));
        else if (matched == KeyBindings.CMD_WANDER)    PacketInit.sendToServer(new CToSWanderCommandPacket(id));
        else if (matched == KeyBindings.CMD_FLY)       PacketInit.sendToServer(new CToSFlyCommandPacket(id));
        else if (matched == KeyBindings.CMD_EAT)       PacketInit.sendToServer(new CToSEatCommandPacket(id));
        else if (matched == KeyBindings.CMD_WORK)      PacketInit.sendToServer(new CToSWorkCommandPacket(id));
    }

    public static List<KeyMapping> allCommandKeys() { return List.of(KeyBindings.COMMAND_KEYS); }

    // ---------------------------------------------------------------
    // Digivice-in-hand detection.
    // ---------------------------------------------------------------

    /**
     * Post-swap check: whether a Digivice is currently in either hand as
     * mc reports it right now. Used by the HUD, where rendering happens
     * <em>before</em> the pollEvents cycle and swap, so mainhand is
     * accurate.
     */
    public static boolean isHoldingDigivice(Minecraft mc) {
        if (mc == null || mc.player == null) return false;
        return holdsDigivice(mc.player.getMainHandItem()) || holdsDigivice(mc.player.getOffhandItem());
    }

    /**
     * Pre-swap check: whether the player was holding a Digivice at the
     * moment {@link #stableSelectedSlot} was snapshotted, regardless of
     * whether vanilla has since flipped {@code selected}. This is what
     * {@link #onKeyInput} must use, since Forge fires {@link InputEvent.Key}
     * AFTER vanilla's hotbar swap and {@code getMainHandItem()} would
     * otherwise return the wrong slot's item.
     */
    private static boolean wasHoldingDigivice(Minecraft mc) {
        if (mc.player == null) return false;
        if (stableSelectedSlot < 0) return false;
        ItemStack preSwapMain = mc.player.getInventory().getItem(stableSelectedSlot);
        return holdsDigivice(preSwapMain) || holdsDigivice(mc.player.getOffhandItem());
    }

    private static boolean holdsDigivice(ItemStack stack) {
        if (stack.isEmpty()) return false;
        for (var reg : TDItemsDigivices.DIGIVICES.getEntries()) {
            if (stack.is(reg.get())) return true;
        }
        return false;
    }
}

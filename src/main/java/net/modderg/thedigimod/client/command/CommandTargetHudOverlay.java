package net.modderg.thedigimod.client.command;

import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.resources.language.I18n;
import net.minecraft.network.chat.Component;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import net.modderg.thedigimod.TheDigiMod;

/**
 * Small HUD line drawn above the hotbar reminding the player the Ctrl+N
 * command shortcuts are live while a Digivice is in hand.
 *
 * <p>This is deliberately dumb: it does NOT resolve which/how many digimon the
 * next shortcut would hit. Earlier it called {@link DigimonTargetResolver#resolve()}
 * — an entity-AABB scan — on every single render frame (so, hundreds of times
 * a second) just to paint a preview string. The player already knows how many
 * digimon they have nearby; that scan only needs to happen once, when a
 * command is actually fired (see {@link DigimonCommandKeyHandler}), not every
 * frame on the mere chance one might be.</p>
 *
 * <p>Hidden entirely when the player isn't holding a Digivice — otherwise it
 * would pollute every unrelated screen. That check alone is free (reads the
 * held item, no world scan).</p>
 */
@OnlyIn(Dist.CLIENT)
public final class CommandTargetHudOverlay {

    /** Overlay id used when registering via RegisterGuiOverlaysEvent. */
    public static final net.minecraft.resources.ResourceLocation ID =
            new net.minecraft.resources.ResourceLocation(TheDigiMod.MOD_ID, "command_target");

    private CommandTargetHudOverlay() {}

    public static void render(net.minecraftforge.client.gui.overlay.ForgeGui gui,
                              GuiGraphics graphics,
                              float partialTick,
                              int screenWidth,
                              int screenHeight) {
        Minecraft mc = Minecraft.getInstance();
        if (mc.player == null || mc.level == null) return;
        if (mc.options.hideGui) return;

        // Only surface the indicator when a Digivice is in hand — otherwise
        // regular gameplay would show it constantly, which is noisy. Also
        // gates the vanilla-hotbar suppression in DigimonCommandKeyHandler, so
        // "HUD visible" and "Ctrl+N is consumed as command" are the same rule.
        if (!DigimonCommandKeyHandler.isHoldingDigivice(mc)) return;

        Font font = mc.font;
        Component line = Component.literal(I18n.get("hud.thedigimod.command_ready"))
                .withStyle(ChatFormatting.GRAY);

        int textWidth = font.width(line);
        int x = (screenWidth - textWidth) / 2;
        // Sit just above the hotbar / experience bar area.
        int y = screenHeight - 59;

        graphics.drawString(font, line, x, y, 0xFFAAAAAA, true);
    }
}

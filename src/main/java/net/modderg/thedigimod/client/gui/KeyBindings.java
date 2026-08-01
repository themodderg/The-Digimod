package net.modderg.thedigimod.client.gui;

import com.mojang.blaze3d.platform.InputConstants;
import net.minecraft.client.KeyMapping;
import net.minecraftforge.client.settings.KeyConflictContext;
import net.minecraftforge.client.settings.KeyModifier;
import org.lwjgl.glfw.GLFW;

public class KeyBindings {
    public static final String KEY_CATEGORY_THEDIGIMOD = "key.category.thedigimod.digimod";
    public static final String KEY_NAVIGATING_DIGIVICE = "key.thedigimod.navigate_digivice";

    public static final KeyMapping NAVIGATING_KEY = new KeyMapping(KEY_NAVIGATING_DIGIVICE, KeyConflictContext.IN_GAME,
            InputConstants.Type.KEYSYM, GLFW.GLFW_KEY_R, KEY_CATEGORY_THEDIGIMOD);

    // ------------------------------------------------------------------
    // Digivice command shortcuts — Ctrl + number row.
    // Ordering is by expected frequency of use, not alphabet, so muscle
    // memory maps "urgency" to the leftmost keys.
    // ------------------------------------------------------------------
    public static final KeyMapping CMD_ATTACK    = ctrl("key.thedigimod.command.attack",    GLFW.GLFW_KEY_1);
    public static final KeyMapping CMD_SIT       = ctrl("key.thedigimod.command.sit",       GLFW.GLFW_KEY_2);
    public static final KeyMapping CMD_FOLLOW    = ctrl("key.thedigimod.command.follow",    GLFW.GLFW_KEY_3);
    public static final KeyMapping CMD_TELEPORT  = ctrl("key.thedigimod.command.teleport",  GLFW.GLFW_KEY_4);
    public static final KeyMapping CMD_WANDER    = ctrl("key.thedigimod.command.wander",    GLFW.GLFW_KEY_5);
    public static final KeyMapping CMD_FLY       = ctrl("key.thedigimod.command.fly",       GLFW.GLFW_KEY_6);
    public static final KeyMapping CMD_EAT       = ctrl("key.thedigimod.command.eat",       GLFW.GLFW_KEY_7);
    public static final KeyMapping CMD_WORK      = ctrl("key.thedigimod.command.work",      GLFW.GLFW_KEY_8);

    // Open inventory / send-to-memory / evolution-line are GUI-only actions
    // (buttons in DigiviceScreenCommands) — deliberately NOT wired to a
    // Ctrl+number shortcut.

    /** All command shortcuts in a fixed order — handy for iteration/registration. */
    public static final KeyMapping[] COMMAND_KEYS = new KeyMapping[]{
            CMD_ATTACK, CMD_SIT, CMD_FOLLOW, CMD_TELEPORT, CMD_WANDER, CMD_FLY,
            CMD_EAT, CMD_WORK
    };

    private static KeyMapping ctrl(String descriptionKey, int glfwKey) {
        // Forge's extended KeyMapping ctor: description, ctx, modifier, type, key, category.
        return new KeyMapping(
                descriptionKey,
                KeyConflictContext.IN_GAME,
                KeyModifier.CONTROL,
                InputConstants.Type.KEYSYM,
                glfwKey,
                KEY_CATEGORY_THEDIGIMOD
        );
    }
}

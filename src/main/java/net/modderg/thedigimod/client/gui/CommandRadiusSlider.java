package net.modderg.thedigimod.client.gui;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.components.AbstractSliderButton;
import net.minecraft.network.chat.Component;
import net.modderg.thedigimod.client.TDClientConfig;

/**
 * Digivice command-radius slider — sets how far (in blocks) the "affect every
 * owned digimon nearby" fallback (used by every Ctrl+N shortcut / GUI command
 * button that isn't aimed at one specific digimon) searches.
 *
 * <p>The mapped range is deliberately non-linear, split at {@link #KNEE}:</p>
 * <ul>
 *   <li>Left end (slider value 0) = 1 block — effectively "only a digimon
 *       standing right on top of me".</li>
 *   <li>{@link #KNEE} (85% across) = the player's current render distance, in
 *       blocks — the practical "as far as you can see" radius.</li>
 *   <li>Right end (value 1) = an approximation of "every chunk the client
 *       could plausibly have loaded" — a little past render distance, since
 *       chunks can stay loaded slightly beyond it (chunk tickets, nearby
 *       players, spawn chunks). Minecraft doesn't expose an exact "currently
 *       loaded radius" API, so this is intentionally a generous ceiling
 *       rather than a precise figure.</li>
 * </ul>
 *
 * <p>The underlying stored value ({@link TDClientConfig#COMMAND_SEARCH_RADIUS_FRACTION})
 * is the 0-1 slider position, not a raw block count — that way it stays a
 * sensible position on the bar even if the player changes their render
 * distance video setting later.</p>
 */
public class CommandRadiusSlider extends AbstractSliderButton {

    private static final double KNEE = 0.85D;
    /** Chunks kept loaded beyond render distance in the common case (chunk tickets, nearby players, spawn chunks). */
    private static final int LOADED_CHUNK_BUFFER = 4;

    public CommandRadiusSlider(int x, int y, int width, int height) {
        super(x, y, width, height, Component.empty(), TDClientConfig.COMMAND_SEARCH_RADIUS_FRACTION.get());
        updateMessage();
    }

    private static int renderDistanceBlocks() {
        return Minecraft.getInstance().options.renderDistance().get() * 16;
    }

    private static int maxBlocks() {
        return renderDistanceBlocks() + LOADED_CHUNK_BUFFER * 16;
    }

    /** Converts a 0-1 slider position into an actual search radius in blocks. */
    public static double radiusFromFraction(double fraction) {
        int renderBlocks = renderDistanceBlocks();
        int max = maxBlocks();
        if (fraction <= KNEE) {
            double t = fraction / KNEE;
            return 1 + (renderBlocks - 1) * t;
        } else {
            double t = (fraction - KNEE) / (1 - KNEE);
            return renderBlocks + (max - renderBlocks) * t;
        }
    }

    /** @return the search radius (in blocks) the player currently has configured. */
    public static double currentRadius() {
        return radiusFromFraction(TDClientConfig.COMMAND_SEARCH_RADIUS_FRACTION.get());
    }

    @Override
    protected void updateMessage() {
        int blocks = (int) Math.round(radiusFromFraction(this.value));
        boolean atMax = this.value >= 1.0D;
        this.setMessage(Component.literal(atMax ? "Radius: all loaded" : "Radius: " + blocks + "m"));
    }

    @Override
    protected void applyValue() {
        TDClientConfig.COMMAND_SEARCH_RADIUS_FRACTION.set(this.value);
        TDClientConfig.COMMAND_SEARCH_RADIUS_FRACTION.save();
    }
}

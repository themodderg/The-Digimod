package net.modderg.thedigimod.client;

import net.minecraftforge.common.ForgeConfigSpec;

public class TDClientConfig {
    public static final ForgeConfigSpec.Builder BUILDER = new ForgeConfigSpec.Builder();
    public static final ForgeConfigSpec SPEC;

    public static final ForgeConfigSpec.ConfigValue<Boolean> SHOULD_RENDER_DIRTY_EFFECT;
    public static final ForgeConfigSpec.ConfigValue<Boolean> SHOULD_RENDER_GLOWMASKS;

    /**
     * Position (0.0-1.0) of the digivice command-radius slider, NOT a block
     * count — a raw block count would go stale the moment the player changes
     * their render distance video setting. See
     * {@link net.modderg.thedigimod.client.gui.CommandRadiusSlider} for how
     * this fraction gets turned into an actual block radius.
     */
    public static final ForgeConfigSpec.DoubleValue COMMAND_SEARCH_RADIUS_FRACTION;

    static {
        BUILDER.push("The Digimod Client Config");

        SHOULD_RENDER_DIRTY_EFFECT = BUILDER.comment("Useful if you have renedering issues do to shader/gpu issues")
                .define("Should dirty digimon effect be rendered: ", false);
        SHOULD_RENDER_GLOWMASKS = BUILDER
                .define("Should glowmasks be rendered for digimon: ", false);

        COMMAND_SEARCH_RADIUS_FRACTION = BUILDER
                .comment("Digivice command-radius slider position (0 = 1 block, 1 = all loaded chunks). Saved across sessions.")
                .defineInRange("Digivice command search radius (slider position): ", 0.2D, 0.0D, 1.0D);

        BUILDER.pop();
        SPEC = BUILDER.build();
    }
}
package net.modderg.thedigimod.server.worldgen;

import com.mojang.serialization.Codec;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderSet;
import net.minecraft.tags.TagKey;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.biome.BiomeGenerationSettings;
import net.minecraft.world.level.biome.MobSpawnSettings;
import net.minecraft.world.level.levelgen.GenerationStep;
import net.minecraft.world.level.levelgen.placement.PlacedFeature;
import net.minecraftforge.common.ForgeMod;
import net.minecraftforge.common.world.BiomeGenerationSettingsBuilder;
import net.minecraftforge.common.world.BiomeModifier;
import net.minecraftforge.common.world.MobSpawnSettingsBuilder;
import net.minecraftforge.common.world.ModifiableBiomeInfo.BiomeInfo.Builder;
import net.minecraftforge.registries.ForgeRegistries;

public record AddOreToBiomeModifier(
        HolderSet<Biome> biomes,
        int veinSize,
        int minHeight,
        int maxHeight,
        Holder<PlacedFeature> oreFeature) implements BiomeModifier {

    @Override
    public void modify(Holder<Biome> biome, Phase phase, Builder builder) {
        if (phase != Phase.ADD || !this.biomes.contains(biome)) {
            return;
        }

        BiomeGenerationSettingsBuilder generationSettings = builder.getGenerationSettings();
        generationSettings.addFeature(GenerationStep.Decoration.UNDERGROUND_ORES, this.oreFeature);
    }

    @Override
    public Codec<? extends BiomeModifier> codec() {
        return ForgeMod.ADD_FEATURES_BIOME_MODIFIER_TYPE.get();
    }
}
package net.modderg.thedigimod.server.tags;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.block.Block;

public class ModTags {

    public static class Blocks {
        public static final TagKey<Block> SPAWN_ALLOW_BLOCKS =
                TagKey.create(
                        Registries.BLOCK,
                        new ResourceLocation("thedigimod", "spawn_allow_blocks")
                );
    }

    public static class EntityTypes {
        public static final TagKey<EntityType<?>> CAVE_DWELLERS =
                TagKey.create(
                        Registries.ENTITY_TYPE,
                        new ResourceLocation("thedigimod", "cave_dwellers")
                );

        public static final TagKey<EntityType<?>> CAVE_BABIES = caveStage("spawns/baby_cave");
        public static final TagKey<EntityType<?>> CAVE_ROOKIES = caveStage("spawns/rookies/cave_biomes");
        public static final TagKey<EntityType<?>> CAVE_CHAMPIONS = caveStage("spawns/champions/cave_biomes");
        public static final TagKey<EntityType<?>> CAVE_ULTIMATES = caveStage("spawns/ultimates/cave_biomes");

        private static TagKey<EntityType<?>> caveStage(String path) {
            return TagKey.create(Registries.ENTITY_TYPE, new ResourceLocation("thedigimod", path));
        }
    }

    public static class Biomes {
        public static final TagKey<Biome> LUSH_CAVES =
                TagKey.create(
                        Registries.BIOME,
                        new ResourceLocation("thedigimod", "lush_caves")
                );

        public static final TagKey<Biome> CAVE_SPAWN_BIOMES =
                TagKey.create(
                        Registries.BIOME,
                        new ResourceLocation("thedigimod", "dripstone_caves_only")
                );
    }
}

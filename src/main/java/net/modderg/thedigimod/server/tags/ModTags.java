package net.modderg.thedigimod.server.tags;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.block.Block;

public class ModTags {

    public static class Blocks {
        public static final TagKey<Block> SPAWN_ALLOW_BLOCKS =
                TagKey.create(
                        Registries.BLOCK,
                        new ResourceLocation("thedigimod", "spawn_allow_blocks")
                );
    }
}

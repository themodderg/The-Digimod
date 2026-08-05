package net.modderg.thedigimod.server.world.spawn;

import net.minecraft.core.BlockPos;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.*;
import net.minecraft.world.level.LevelAccessor;
import net.modderg.thedigimod.server.tags.ModTags;

public class ModSpawnRules {

    public static boolean canSpawnOnAllowedBlocks(
            EntityType<? extends Mob> type,
            LevelAccessor level,
            MobSpawnType reason,
            BlockPos pos,
            RandomSource random
    ) {
        boolean allowed = level.getBlockState(pos.below()).is(ModTags.Blocks.SPAWN_ALLOW_BLOCKS);

        SpawnDebugDump.logAttempt(type, level, pos, allowed);

        return allowed;
    }
}

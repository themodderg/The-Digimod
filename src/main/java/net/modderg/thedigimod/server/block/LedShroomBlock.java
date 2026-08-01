package net.modderg.thedigimod.server.block;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.BonemealableBlock;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.NotNull;

public class LedShroomBlock extends Block implements BonemealableBlock {

    public LedShroomBlock(Properties properties) {
        super(properties);
    }

    @Override
    public boolean isValidBonemealTarget(@NotNull LevelReader level, @NotNull BlockPos pos, @NotNull BlockState state, boolean isClient) {
        return true;
    }

    @Override
    public boolean isBonemealSuccess(@NotNull Level level, @NotNull RandomSource random, @NotNull BlockPos pos, @NotNull BlockState state) {
        return true;
    }

    @Override
    public void performBonemeal(@NotNull ServerLevel level, @NotNull RandomSource random, @NotNull BlockPos pos, @NotNull BlockState state) {
        int toSpawn = 1 + random.nextInt(2); // 1-2 new shrooms
        int spawned = 0;

        for (int attempts = 0; attempts < 16 && spawned < toSpawn; attempts++) {
            BlockPos target = pos.offset(random.nextInt(5) - 2, random.nextInt(3) - 1, random.nextInt(5) - 2);

            if (target.equals(pos)) continue;

            if (level.isEmptyBlock(target) && level.getBlockState(target.below()).is(Blocks.DEEPSLATE)) {
                level.setBlock(target, this.defaultBlockState(), 2);
                spawned++;
            }
        }
    }
}

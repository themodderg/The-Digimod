package net.modderg.thedigimod.server.world.spawn;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.tags.TagKey;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.level.GameRules;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.registries.ForgeRegistries;
import net.modderg.thedigimod.server.TDConfig;
import net.modderg.thedigimod.server.entity.DigimonEntity;
import net.modderg.thedigimod.server.tags.ModTags;

import java.util.ArrayList;
import java.util.List;

@Mod.EventBusSubscriber(modid = "thedigimod", bus = Mod.EventBusSubscriber.Bus.FORGE)
public class CaveDigimonSpawner {

    private static final int INTERVAL_TICKS = 100;
    private static final int LOCAL_CAP = 14;
    private static final int LOCAL_RADIUS = 64;
    private static final int MIN_DIST = 24;
    private static final int MAX_DIST = 56;
    private static final int TRIES = 64;
    private static final int MAX_PACK = 3;

    private record StagePool(TagKey<EntityType<?>> tag, int weight) {}

    private static final List<StagePool> STAGES = List.of(
            new StagePool(ModTags.EntityTypes.CAVE_BABIES, 15),
            new StagePool(ModTags.EntityTypes.CAVE_ROOKIES, 16),
            new StagePool(ModTags.EntityTypes.CAVE_CHAMPIONS, 10),
            new StagePool(ModTags.EntityTypes.CAVE_ULTIMATES, 5)
    );

    @SubscribeEvent
    public static void onLevelTick(TickEvent.LevelTickEvent event) {
        if (event.phase != TickEvent.Phase.END || !(event.level instanceof ServerLevel level))
            return;
        if (level.getGameTime() % INTERVAL_TICKS != 0)
            return;
        if (!TDConfig.CAN_SPAWN_DIGIMON.get() || !level.getGameRules().getBoolean(GameRules.RULE_DOMOBSPAWNING))
            return;

        for (ServerPlayer player : level.players()) {
            if (!player.isSpectator())
                trySpawnAround(level, player);
        }
    }

    private static void trySpawnAround(ServerLevel level, ServerPlayer player) {

        List<DigimonEntity> near = level.getEntitiesOfClass(
                DigimonEntity.class,
                player.getBoundingBox().inflate(LOCAL_RADIUS),
                d -> !d.isTame() && d.getType().is(ModTags.EntityTypes.CAVE_DWELLERS));

        if (near.size() >= LOCAL_CAP)
            return;

        RandomSource random = level.random;

        for (int i = 0; i < TRIES; i++) {

            double angle = random.nextDouble() * Math.PI * 2;
            double dist = MIN_DIST + random.nextDouble() * (MAX_DIST - MIN_DIST);
            int x = player.getBlockX() + (int) (Math.cos(angle) * dist);
            int z = player.getBlockZ() + (int) (Math.sin(angle) * dist);
            int y = player.getBlockY() + Mth.randomBetweenInclusive(random, -16, 16);
            BlockPos pos = findFloor(level, new BlockPos(x, y, z));

            if (pos == null)
                continue;

            EntityType<?> type = pickSpecies(random);
            if (type == null)
                continue;

            int pack = 1 + random.nextInt(MAX_PACK);
            for (int p = 0; p < pack; p++) {
                BlockPos packPos = p == 0 ? pos
                        : findFloor(level, pos.offset(random.nextInt(7) - 3, 2, random.nextInt(7) - 3));
                if (packPos != null)
                    spawn(level, type, packPos);
            }
            return;
        }
    }

    private static BlockPos findFloor(ServerLevel level, BlockPos start) {
        if (!level.isLoaded(start) || !level.getBiome(start).is(ModTags.Biomes.CAVE_SPAWN_BIOMES))
            return null;

        BlockPos pos = start;
        for (int down = 0; down < 8; down++, pos = pos.below()) {
            if (!level.getBlockState(pos).isAir())
                break;
            if (level.getBlockState(pos.above()).isAir()
                    && level.getBlockState(pos.below()).is(ModTags.Blocks.SPAWN_ALLOW_BLOCKS))
                return pos;
        }
        return null;
    }

    private static EntityType<?> pickSpecies(RandomSource random) {
        List<EntityType<?>> pool = new ArrayList<>();
        List<Integer> weights = new ArrayList<>();
        int total = 0;

        for (StagePool stage : STAGES)
            for (EntityType<?> type : ForgeRegistries.ENTITY_TYPES.tags().getTag(stage.tag())) {
                pool.add(type);
                weights.add(stage.weight());
                total += stage.weight();
            }

        if (total == 0)
            return null;

        int roll = random.nextInt(total);
        for (int i = 0; i < pool.size(); i++) {
            roll -= weights.get(i);
            if (roll < 0)
                return pool.get(i);
        }
        return null;
    }

    private static void spawn(ServerLevel level, EntityType<?> type, BlockPos pos) {
        if (!(type.create(level) instanceof Mob mob))
            return;

        mob.moveTo(pos.getX() + 0.5, pos.getY(), pos.getZ() + 0.5, level.random.nextFloat() * 360f, 0f);

        if (!level.noCollision(mob)) {
            mob.discard();
            return;
        }

        net.minecraftforge.event.ForgeEventFactory.onFinalizeSpawn(
                mob, level, level.getCurrentDifficultyAt(pos), MobSpawnType.NATURAL, null, null);
        level.addFreshEntityWithPassengers(mob);
    }
}

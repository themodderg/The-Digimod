package net.modderg.thedigimod.server.world.spawn;

import com.mojang.logging.LogUtils;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.level.NaturalSpawner;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.biome.MobSpawnSettings;
import net.minecraftforge.event.server.ServerStartedEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.registries.ForgeRegistries;
import org.slf4j.Logger;

import java.lang.reflect.Field;
import java.util.Arrays;

// temporary diagnostic, delete once cave spawns are confirmed working
@Mod.EventBusSubscriber(modid = "thedigimod", bus = Mod.EventBusSubscriber.Bus.FORGE)
public class SpawnDebugDump {

    private static final Logger LOGGER = LogUtils.getLogger();

    public static void logAttempt(EntityType<?> type, net.minecraft.world.level.LevelAccessor level, net.minecraft.core.BlockPos pos, boolean allowed) {
        if (type.is(net.modderg.thedigimod.server.tags.ModTags.EntityTypes.CAVE_DWELLERS))
            LOGGER.info("[spawn-debug] attempt {} at {} below={} allowed={}",
                    ForgeRegistries.ENTITY_TYPES.getKey(type), pos.toShortString(),
                    level.getBlockState(pos.below()).getBlock(), allowed);
    }

    @SubscribeEvent
    public static void onEntityJoin(net.minecraftforge.event.entity.EntityJoinLevelEvent event) {
        if (event.getLevel().isClientSide()) return;
        if (event.getEntity().getType().is(net.modderg.thedigimod.server.tags.ModTags.EntityTypes.CAVE_DWELLERS))
            LOGGER.info("[spawn-debug] JOINED {} at {}",
                    ForgeRegistries.ENTITY_TYPES.getKey(event.getEntity().getType()),
                    event.getEntity().blockPosition().toShortString());
    }

    @SubscribeEvent
    public static void onServerStarted(ServerStartedEvent event) {

        LOGGER.info("[spawn-debug] MobCategory.values() = {}", Arrays.toString(MobCategory.values()));

        try {
            Field f = NaturalSpawner.class.getDeclaredField("SPAWNING_CATEGORIES");
            f.setAccessible(true);
            LOGGER.info("[spawn-debug] NaturalSpawner.SPAWNING_CATEGORIES = {}", Arrays.toString((MobCategory[]) f.get(null)));
        } catch (Exception e) {
            LOGGER.info("[spawn-debug] could not read SPAWNING_CATEGORIES: {}", e.toString());
        }

        for (String name : new String[]{"sunamon", "golemon", "groundramon", "agumon"}) {
            EntityType<?> type = ForgeRegistries.ENTITY_TYPES.getValue(new ResourceLocation("thedigimod", name));
            LOGGER.info("[spawn-debug] entity {} category = {}", name, type == null ? "NOT FOUND" : type.getCategory());
        }

        Holder<Biome> dripstone = event.getServer().registryAccess()
                .registryOrThrow(Registries.BIOME)
                .getHolderOrThrow(net.minecraft.resources.ResourceKey.create(Registries.BIOME, new ResourceLocation("minecraft", "dripstone_caves")));

        MobSpawnSettings settings = dripstone.value().getMobSettings();
        for (MobCategory cat : MobCategory.values()) {
            var mobs = settings.getMobs(cat).unwrap();
            if (!mobs.isEmpty())
                LOGGER.info("[spawn-debug] dripstone_caves {} -> {}", cat, mobs);
        }
    }
}

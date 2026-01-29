package net.modderg.thedigimod.server.world.spawn;

import net.minecraft.world.entity.*;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraftforge.event.entity.SpawnPlacementRegisterEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.registries.ForgeRegistries;

@Mod.EventBusSubscriber(
        modid = "thedigimod",
        bus = Mod.EventBusSubscriber.Bus.MOD
)
public class ModSpawns {

    @SubscribeEvent
    public static void registerSpawnPlacements(
            SpawnPlacementRegisterEvent event
    ) {
        for (EntityType<?> entityType : ForgeRegistries.ENTITY_TYPES) {

            var key = ForgeRegistries.ENTITY_TYPES.getKey(entityType);
            if (key == null) continue;

            if (!key.getNamespace().equals("thedigimod")) {
                continue;
            }

            if (!Mob.class.isAssignableFrom(entityType.getBaseClass())) {
                continue;
            }

            @SuppressWarnings("unchecked")
            EntityType<? extends Mob> mobType =
                    (EntityType<? extends Mob>) entityType;

            event.register(
                    mobType,
                    SpawnPlacements.Type.ON_GROUND,
                    Heightmap.Types.MOTION_BLOCKING_NO_LEAVES,
                    ModSpawnRules::canSpawnOnAllowedBlocks,
                    SpawnPlacementRegisterEvent.Operation.REPLACE
            );
        }
    }
}

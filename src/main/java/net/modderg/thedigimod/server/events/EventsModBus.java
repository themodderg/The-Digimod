package net.modderg.thedigimod.server.events;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.SpawnPlacements;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraftforge.event.entity.SpawnPlacementRegisterEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.common.capabilities.RegisterCapabilitiesEvent;

import net.minecraftforge.registries.RegistryObject;
import net.modderg.thedigimod.TheDigiMod;
import net.modderg.thedigimod.server.entity.CustomDigimon;
import net.modderg.thedigimod.server.entity.InitDigimons;
import net.modderg.thedigimod.server.goods.AbstractTrainingGood;
import net.modderg.thedigimod.server.goods.InitGoods;
import net.modderg.thedigimod.server.events.EventsBus.*;

@Mod.EventBusSubscriber(modid=TheDigiMod.MOD_ID, bus = Mod.EventBusSubscriber.Bus.MOD)
public class EventsModBus {

    @SubscribeEvent
    public static void onSpawnPlacementRegister(SpawnPlacementRegisterEvent event) {

        for (RegistryObject<EntityType<?>> dig : InitDigimons.DIGIMONS.getEntries()) {

            EntityType<CustomDigimon> digimon = (EntityType<CustomDigimon>) dig.get();

            boolean wuter = digimon.equals(InitDigimons.OCTOMON.get())||
                    digimon.equals(InitDigimons.PUYOMON.get())||
                    digimon.equals(InitDigimons.PUYOYOMON.get())||
                    digimon.equals(InitDigimons.GESOMON.get())||
                    digimon.equals(InitDigimons.KARATUKINUMEMON.get())||
                    digimon.equals(InitDigimons.ARCHELOMON.get());

            SpawnPlacements.Type placement = wuter? SpawnPlacements.Type.NO_RESTRICTIONS : SpawnPlacements.Type.ON_GROUND;

            event.register(digimon, placement, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES,
                    (a,b,c,d,e) -> CustomDigimon.checkDigimonSpawnRules(), SpawnPlacementRegisterEvent.Operation.AND);
        }

        InitGoods.GOODS.getEntries().forEach(good -> {
            EntityType<AbstractTrainingGood> goodType = (EntityType<AbstractTrainingGood>) good.get();

            SpawnPlacements.register(goodType, SpawnPlacements.Type.ON_GROUND,
                    Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, (a,b,c,d,e) -> true);
        });
    }

    @SubscribeEvent
    public static void OnRegisterCapabilities(RegisterCapabilitiesEvent event) {
        event.register(PlayerVariables.class);
    }
}
package net.modderg.thedigimod.server.events;

import com.google.gson.GsonBuilder;
import com.mojang.brigadier.CommandDispatcher;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraftforge.event.AddReloadListenerEvent;
import net.minecraftforge.event.RegisterCommandsEvent;
import net.minecraftforge.event.entity.EntityJoinLevelEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.modderg.thedigimod.server.commands.DigimodCommandSummonAll;
import net.modderg.thedigimod.server.entity.CustomDigimon;
import net.modderg.thedigimod.client.packet.CToSEntityJoinedClientPacket;
import net.modderg.thedigimod.server.packet.PacketInit;

@Mod.EventBusSubscriber(bus= Mod.EventBusSubscriber.Bus.FORGE)
public class ForgeBusEvents {

    @SubscribeEvent
    public static void onRegisterCommands(RegisterCommandsEvent event) {
        CommandDispatcher<CommandSourceStack> dispatcher = event.getDispatcher();

        dispatcher.register(Commands.literal("summonAllDigimon")
                .requires(cs -> cs.hasPermission(2))
                .executes(DigimodCommandSummonAll::summonAllMobs)
        );
    }

    @SubscribeEvent
    public static void onEntityJoinServerWorld(EntityJoinLevelEvent event) {
        if(event.getEntity() instanceof CustomDigimon cd){
            if(cd.level().isClientSide())
                PacketInit.sendToServer(new CToSEntityJoinedClientPacket(cd.getId()));
            cd.initInventory();
        }
    }

    public static RelaodListener THE_DIGIMON_RELOAD_LISTENER = new RelaodListener((new GsonBuilder()).create(),"digimon");

    @SubscribeEvent
    public static void onAddReloadListener(AddReloadListenerEvent event) {
        event.addListener(THE_DIGIMON_RELOAD_LISTENER);
    }
}
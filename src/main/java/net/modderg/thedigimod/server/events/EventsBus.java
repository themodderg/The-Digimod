package net.modderg.thedigimod.server.events;

import java.util.HashSet;
import java.util.Set;
import java.util.function.Supplier;

import org.jetbrains.annotations.NotNull;

import net.minecraft.client.Minecraft;
import net.minecraft.core.Direction;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.StringTag;
import net.minecraft.nbt.Tag;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.TamableAnimal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.block.Block;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.common.capabilities.CapabilityManager;
import net.minecraftforge.common.capabilities.CapabilityToken;
import net.minecraftforge.common.capabilities.ICapabilitySerializable;
import net.minecraftforge.common.util.FakePlayer;
import net.minecraftforge.common.util.LazyOptional;
import net.minecraftforge.event.AttachCapabilitiesEvent;
import net.minecraftforge.event.entity.EntityJoinLevelEvent;
import net.minecraftforge.event.entity.player.PlayerEvent;
import net.minecraftforge.event.level.BlockEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.network.NetworkEvent;
import net.minecraftforge.network.PacketDistributor;
import net.modderg.thedigimod.TheDigiMod;
import net.modderg.thedigimod.server.advancements.TDAdvancements;
import net.modderg.thedigimod.server.block.TDBlocks;

@Mod.EventBusSubscriber
public class EventsBus {

    @SubscribeEvent
    public static void onBlockBreak(BlockEvent.BreakEvent event) {
        if (!(event.getPlayer() instanceof ServerPlayer player)) return;

        Block block = event.getState().getBlock();
        if (block == TDBlocks.CARD_DEEPSLATE_ORE.get() || block == TDBlocks.CARD_ORE.get())
            TDAdvancements.grantAdvancement(player, TDAdvancements.MINE_DIGICARD);
    }

    @SubscribeEvent
    public static void onPlayerLoggedInSyncPlayerVariables(PlayerEvent.PlayerLoggedInEvent event) {
        if (!event.getEntity().level().isClientSide())
            (event.getEntity().getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables())).syncPlayerVariables(event.getEntity());
    }

    @SubscribeEvent
    public static void onPlayerRespawnedSyncPlayerVariables(PlayerEvent.PlayerRespawnEvent event) {
        if (!event.getEntity().level().isClientSide())
            ( event.getEntity().getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables())).syncPlayerVariables(event.getEntity());
    }

    @SubscribeEvent
    public static void onPlayerChangedDimensionSyncPlayerVariables(PlayerEvent.PlayerChangedDimensionEvent event) {
        if (!event.getEntity().level().isClientSide())
            (event.getEntity().getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables())).syncPlayerVariables(event.getEntity());
    }

    @SubscribeEvent
    public static void clonePlayer(PlayerEvent.Clone event) {
        event.getOriginal().revive();
        PlayerVariables original = (event.getOriginal().getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()));
        PlayerVariables clone = (event.getEntity().getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()));
        clone.firstJoin = original.firstJoin;
        clone.unlockedDigimon = new HashSet<>(original.unlockedDigimon);
    }

    public static final Capability<PlayerVariables> PLAYER_VARIABLES_CAPABILITY = CapabilityManager.get(new CapabilityToken<PlayerVariables>() {
    });

    @Mod.EventBusSubscriber
    static class PlayerVariablesProvider implements ICapabilitySerializable<Tag> {
        @SubscribeEvent
        public static void onAttachCapabilities(AttachCapabilitiesEvent<Entity> event) {
            if (event.getObject() instanceof Player && !(event.getObject() instanceof FakePlayer))
                event.addCapability(new ResourceLocation("thedigimod", "player_variables"), new PlayerVariablesProvider());
        }

        private final PlayerVariables playerVariables = new PlayerVariables();
        private final LazyOptional<PlayerVariables> instance = LazyOptional.of(() -> playerVariables);

        @Override
        public <T> @NotNull LazyOptional<T> getCapability(Capability<T> cap, Direction side) {
            return cap == PLAYER_VARIABLES_CAPABILITY ? instance.cast() : LazyOptional.empty();
        }

        @Override
        public Tag serializeNBT() {
            return playerVariables.writeNBT();
        }

        @Override
        public void deserializeNBT(Tag nbt) {
            playerVariables.readNBT(nbt);
        }
    }

    public static class PlayerVariables {
        public boolean firstJoin = false;
        public Set<String> unlockedDigimon = new HashSet<>();

        public void syncPlayerVariables(Entity entity) {
            if (entity instanceof ServerPlayer serverPlayer)
                TheDigiMod.PACKET_HANDLER.send(PacketDistributor.PLAYER.with(() -> serverPlayer), new PlayerVariablesSyncMessage(this));
        }

        public Tag writeNBT() {
            CompoundTag nbt = new CompoundTag();
            nbt.putBoolean("firstJoin", firstJoin);

            ListTag list = new ListTag();
            for (String species : unlockedDigimon) {
                list.add(StringTag.valueOf(species));
            }
            nbt.put("unlockedDigimon", list);
            return nbt;
        }

        public void readNBT(Tag Tag) {
            CompoundTag nbt = (CompoundTag) Tag;
            firstJoin = nbt.getBoolean("firstJoin");

            unlockedDigimon.clear();
            ListTag list = nbt.getList("unlockedDigimon", Tag.TAG_STRING);
            for (int i = 0; i < list.size(); i++ ) {
                unlockedDigimon.add(list.getString(i));
            }
        }
    }

    public static class PlayerVariablesSyncMessage {
        public PlayerVariables data;

        public PlayerVariablesSyncMessage(FriendlyByteBuf buffer) {
            this.data = new PlayerVariables();
            this.data.readNBT(buffer.readNbt());
        }

        public PlayerVariablesSyncMessage(PlayerVariables data) {
            this.data = data;
        }

        public static void buffer(PlayerVariablesSyncMessage message, FriendlyByteBuf buffer) {
            buffer.writeNbt((CompoundTag) message.data.writeNBT());
        }

        public static void handler(PlayerVariablesSyncMessage message, Supplier<NetworkEvent.Context> contextSupplier) {
            NetworkEvent.Context context = contextSupplier.get();
            context.enqueueWork(() -> {
                if (!context.getDirection().getReceptionSide().isServer()) {
                    assert Minecraft.getInstance().player != null;
                    PlayerVariables variables = Minecraft.getInstance().player.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables());
                    variables.firstJoin = message.data.firstJoin;
                    variables.unlockedDigimon = new HashSet<>(message.data.unlockedDigimon);
                }
            });
            context.setPacketHandled(true);
        }
    }

    @SubscribeEvent
    public static void onPlayerLoggedIn(PlayerEvent.PlayerLoggedInEvent event) {
        FirstJoinStuff.giveFirstJoinItems(event.getEntity());
    }

    @SubscribeEvent
    public static void onEntityJoin(EntityJoinLevelEvent event) {
        if (event.getEntity() instanceof TamableAnimal tamable)
            if (tamable.isTame() && tamable.getOwner() instanceof Player player)
                saveTamedEntityType(player, tamable.getType());
    }

    public static void saveTamedEntityType(Player player, EntityType<?> entityType) {
        CompoundTag playerData = player.getPersistentData();

        ListTag tamedEntities = playerData.getList("TamedEntities", 8);

        String entityTypeName = EntityType.getKey(entityType).toString();

        if (!tamedEntities.contains(StringTag.valueOf(entityTypeName)))
            tamedEntities.add(StringTag.valueOf(entityTypeName));

        playerData.put("TamedEntities", tamedEntities);

        checkCollectingAdvancementCompletion(player, playerData.getList("TamedEntities", 8));

        if (player instanceof ServerPlayer sPlayer) {
            ResourceLocation key = EntityType.getKey(entityType);
            if (TheDigiMod.MOD_ID.equals(key.getNamespace())) {
                unlockDigimonSpecies(sPlayer, key.getPath());
            }
        }
    }

    public static void checkCollectingAdvancementCompletion(Player player, ListTag tList){
        if (!(player instanceof ServerPlayer sPlayer)) return;

        if(tList.size() >= 5)
            TDAdvancements.grantAdvancement(sPlayer, TDAdvancements.PARTY);

        if(tList.contains(StringTag.valueOf("thedigimod:agumon"))
                && tList.contains(StringTag.valueOf("thedigimod:gabumon")))
            TDAdvancements.grantAdvancement(sPlayer, TDAdvancements.COLLECTOR_VTAMER);
        if(tList.contains(StringTag.valueOf("thedigimod:garurumon"))
                && tList.contains(StringTag.valueOf("thedigimod:veedramon")))
            TDAdvancements.grantAdvancement(sPlayer, TDAdvancements.COLLECTOR_VTAMER2);
        if(tList.contains(StringTag.valueOf("thedigimod:weregarurumon"))
                && tList.contains(StringTag.valueOf("thedigimod:aeroveedramon")))
            TDAdvancements.grantAdvancement(sPlayer, TDAdvancements.COLLECTOR_VTAMER3);
    }

    public static void unlockDigimonSpecies(ServerPlayer player, String species) {
        player.getCapability(PLAYER_VARIABLES_CAPABILITY, null).ifPresent(vars -> {
            if (vars.unlockedDigimon.add(species)) {
                vars.syncPlayerVariables(player);
            }
        });
    }
        
    public static boolean isSpeciesUnlocked(Player player, String species) {
        if (player == null) return false;
        return player.getCapability(PLAYER_VARIABLES_CAPABILITY, null)
            .map(vars -> vars.unlockedDigimon.contains(species))
            .orElse(false);
    }
}

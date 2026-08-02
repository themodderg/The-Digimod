package net.modderg.thedigimod.server.loot;

import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.storage.loot.predicates.LootItemConditionType;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;
import net.modderg.thedigimod.TheDigiMod;

public class ModLootConditions {
    public static final DeferredRegister<LootItemConditionType> LOOT_CONDITIONS =
            DeferredRegister.create(Registries.LOOT_CONDITION_TYPE, TheDigiMod.MOD_ID);

    public static final RegistryObject<LootItemConditionType> BLOCK_STATE_TAG =
            LOOT_CONDITIONS.register("block_state_tag", () -> new LootItemConditionType(new BlockStateTagCondition.Serializer()));
}

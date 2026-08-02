package net.modderg.thedigimod.server.loot;

import com.google.common.collect.ImmutableSet;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonObject;
import com.google.gson.JsonSerializationContext;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.util.GsonHelper;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.loot.LootContext;
import net.minecraft.world.level.storage.loot.parameters.LootContextParam;
import net.minecraft.world.level.storage.loot.parameters.LootContextParams;
import net.minecraft.world.level.storage.loot.predicates.LootItemCondition;
import net.minecraft.world.level.storage.loot.predicates.LootItemConditionType;

import java.util.Set;

// Like vanilla's "minecraft:block_state_property", but matches against a block tag
// instead of a single block - so it stays correct as tag membership changes (e.g.
// new leaves added by other mods/datapacks) instead of needing a hardcoded block list.
//
// Reads LootContextParams.BLOCK_STATE (the state captured at break time), NOT the
// live world - by the time a block-break loot table runs, ServerPlayerGameMode has
// already removed the block from the world, so a "minecraft:location_check" against
// the world at that position always sees air. This is why leaves drops via
// forge:add_item global loot modifiers need this instead of location_check.
public class BlockStateTagCondition implements LootItemCondition {
    private final TagKey<Block> tag;

    private BlockStateTagCondition(TagKey<Block> tag) {
        this.tag = tag;
    }

    @Override
    public LootItemConditionType getType() {
        return ModLootConditions.BLOCK_STATE_TAG.get();
    }

    @Override
    public Set<LootContextParam<?>> getReferencedContextParams() {
        return ImmutableSet.of(LootContextParams.BLOCK_STATE);
    }

    @Override
    public boolean test(LootContext lootContext) {
        BlockState blockState = lootContext.getParamOrNull(LootContextParams.BLOCK_STATE);
        return blockState != null && blockState.is(tag);
    }

    public static class Serializer implements net.minecraft.world.level.storage.loot.Serializer<BlockStateTagCondition> {
        @Override
        public void serialize(JsonObject json, BlockStateTagCondition condition, JsonSerializationContext ctx) {
            json.addProperty("tag", condition.tag.location().toString());
        }

        @Override
        public BlockStateTagCondition deserialize(JsonObject json, JsonDeserializationContext ctx) {
            ResourceLocation tagId = new ResourceLocation(GsonHelper.getAsString(json, "tag"));
            return new BlockStateTagCondition(TagKey.create(Registries.BLOCK, tagId));
        }
    }
}

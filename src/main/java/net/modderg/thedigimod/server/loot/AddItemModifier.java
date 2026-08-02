package net.modderg.thedigimod.server.loot;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.storage.loot.LootContext;
import net.minecraft.world.level.storage.loot.predicates.LootItemCondition;
import net.minecraftforge.common.loot.IGlobalLootModifier;
import net.minecraftforge.common.loot.LootModifier;
import org.jetbrains.annotations.NotNull;

// Forge stopped shipping a built-in "forge:add_item" global loot modifier once GLM
// serializers moved to the Codec-based registry (ForgeRegistries.GLOBAL_LOOT_MODIFIER_SERIALIZERS) -
// pre-Codec Forge versions had one, and a lot of older tutorials/wikis still reference it,
// but on 1.20.1/47.4.10 "forge:add_item" resolves to nothing. The datapack entry referencing
// it was silently ignored (no registered codec for that name), so the leaves loot modifier
// never actually ran regardless of its conditions. This is our own replacement, registered
// under our mod id (see ModLootConditions... actually ModGlobalLootModifiers) as
// "thedigimod:add_item".
public class AddItemModifier extends LootModifier {
    public static final Codec<AddItemModifier> CODEC = RecordCodecBuilder.create(inst ->
            codecStart(inst).and(
                    BuiltInRegistries.ITEM.byNameCodec().fieldOf("item").forGetter(m -> m.item)
            ).apply(inst, AddItemModifier::new)
    );

    private final Item item;

    public AddItemModifier(LootItemCondition[] conditions, Item item) {
        super(conditions);
        this.item = item;
    }

    @NotNull
    @Override
    protected ObjectArrayList<ItemStack> doApply(ObjectArrayList<ItemStack> generatedLoot, LootContext context) {
        generatedLoot.add(new ItemStack(item));
        return generatedLoot;
    }

    @Override
    public Codec<? extends IGlobalLootModifier> codec() {
        return ModGlobalLootModifiers.ADD_ITEM.get();
    }
}

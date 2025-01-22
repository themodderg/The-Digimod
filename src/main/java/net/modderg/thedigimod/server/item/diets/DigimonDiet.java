package net.modderg.thedigimod.server.item.diets;

import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import oshi.util.tuples.Pair;

public class DigimonDiet {

    public final ItemStack maxTierFood;
    public final ItemStack highTierFood;
    public final ItemStack midTierFood;
    public final ItemStack lowTierFood;

    public DigimonDiet(Item low, Item mid, Item high, Item max) {
        this.maxTierFood = new ItemStack(max);
        this.highTierFood = new ItemStack(high);
        this.midTierFood = new ItemStack(mid);
        this.lowTierFood = new ItemStack(low);
    }

    public boolean isPartOfDiet(ItemStack itemStack){
        return itemStack.equals(maxTierFood) || itemStack.equals(highTierFood) || itemStack.equals(midTierFood) || itemStack.equals(lowTierFood);
    }

    public Pair<Integer, Integer> getCaloriesAndHeal(ItemStack itemStack){
        if(itemStack.equals(maxTierFood))
            return new Pair<>(200, 60);
        else if(itemStack.equals(highTierFood))
            return new Pair<>(100, 25);
        else if(itemStack.equals(midTierFood))
            return new Pair<>(50, 10);
        else
            return new Pair<>(25, 5);
    }
}

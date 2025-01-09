package net.modderg.thedigimod.server.item.diets;

import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Items;
import net.modderg.thedigimod.server.block.BlocksInit;
import net.modderg.thedigimod.server.item.InitItems;

public class DietInit {

    public static DigimonDiet getDiet(String diet) {
        return switch (diet) {
            case "baby" -> BBY_DIET;
            case "seafood" -> SEA_DIET;
            case "rock" -> ROCK_DIET;
            case "carnivore" -> CARNIVORE_DIET;
            case "poop" -> CRAP_DIET;
            case "bug" -> BUG_DIET;
            case "scrap" -> SCRAP_DIET;
            case "botanic" -> BOTANIC_DIET;
            case "herbivore" -> HERBIVORE_DIET;
            default -> REGULAR_DIET;
        };
    }

    public final static DigimonDiet BBY_DIET = new DigimonDiet(
            Items.SUGAR, InitItems.DIGI_MEAT.get(), Items.MILK_BUCKET, InitItems.DIGI_CAKE.get());

    public final static DigimonDiet BUG_DIET = new DigimonDiet(
            Items.SUGAR, InitItems.DIGI_MEAT.get(), Items.HONEYCOMB, Items.HONEY_BOTTLE);

    public final static DigimonDiet ROCK_DIET = new DigimonDiet(
            InitItems.DIGI_MEAT.get(), Items.COAL, BlocksInit.LED_SHROOM_ITEM.get(), Items.AMETHYST_SHARD);

    public final static DigimonDiet SEA_DIET = new DigimonDiet(
            InitItems.DIGI_MEAT.get(), InitItems.DIGI_MEAT_BIG.get(), Items.SALMON, InitItems.DIGI_SUSHI.get());

    public final static DigimonDiet CARNIVORE_DIET = new DigimonDiet(
            Items.BONE, InitItems.DIGI_MEAT.get(), InitItems.DIGI_MEAT_BIG.get(), InitItems.DIGI_RIBS.get());

    public final static DigimonDiet CRAP_DIET = new DigimonDiet(
            InitItems.DIGI_MEAT.get(), InitItems.DIGI_MEAT_ROTTEN.get(), InitItems.POOP.get(), InitItems.GOLD_POOP.get());

    public final static DigimonDiet SCRAP_DIET = new DigimonDiet(
            InitItems.DIGI_MEAT.get(), Items.IRON_NUGGET, Items.COPPER_INGOT, Items.IRON_INGOT);

    public final static DigimonDiet BOTANIC_DIET = new DigimonDiet(
            InitItems.DIGI_MEAT.get(), Items.BONE_MEAL, InitItems.DIGI_MEAT_BIG.get(), Items.WATER_BUCKET);

    public final static DigimonDiet HERBIVORE_DIET = new DigimonDiet(
            InitItems.DIGI_MEAT.get(), Items.BONE_MEAL, InitItems.DIGI_MEAT_BIG.get(), Items.POTION);

    public final static DigimonDiet REGULAR_DIET = new DigimonDiet(
            InitItems.GUILMON_BREAD.get(), InitItems.DIGI_MEAT.get(), InitItems.DIGI_MEAT_BIG.get(), InitItems.DIGI_CAKE.get());
}

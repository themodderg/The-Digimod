package net.modderg.thedigimod.server.item;

import net.minecraft.world.item.Item;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import net.modderg.thedigimod.TheDigiMod;
import net.modderg.thedigimod.server.entity.TDEntities;
import net.modderg.thedigimod.server.item.custom.BabyDigimonItem;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class BabyDigimonItems {

    public static void register(IEventBus bus) {
        BABIES.register(bus);
        init();
    }

    public static final DeferredRegister<Item> BABIES = DeferredRegister.create(ForgeRegistries.ITEMS, TheDigiMod.MOD_ID);

    public static Map<String, RegistryObject<Item>> babiesMap;

    public static void init() {

        List<RegistryObject<Item>> itemList = BABIES.getEntries().stream().toList();
        List<String> itemNameList = BABIES.getEntries().stream().map(e -> e.getId().getPath()).toList();

        babiesMap = IntStream.range(0, itemNameList.size())
                .boxed()
                .collect(Collectors.toMap(itemNameList::get, itemList::get));
    }

    public static final RegistryObject<Item> BOTAMON = BABIES.register("botamon", () -> new BabyDigimonItem(new Item.Properties().stacksTo(16).fireResistant(), TDEntities.BOTAMON));
    public static final RegistryObject<Item> CHICOMON = BABIES.register("chicomon", () -> new BabyDigimonItem(new Item.Properties().stacksTo(16).fireResistant(), TDEntities.CHICOMON));
    public static final RegistryObject<Item> JYARIMON = BABIES.register("jyarimon", () -> new BabyDigimonItem(new Item.Properties().stacksTo(16).fireResistant(), TDEntities.JYARIMON));
    public static final RegistryObject<Item> PETITMON = BABIES.register("petitmon", () -> new BabyDigimonItem(new Item.Properties().stacksTo(16).fireResistant(), TDEntities.PETITMON));

    public static final RegistryObject<Item> DATIRIMON = BABIES.register("datirimon", () -> new BabyDigimonItem(new Item.Properties().stacksTo(16).fireResistant(), TDEntities.PIPMON));
    public static final RegistryObject<Item> PUYOMON = BABIES.register("puyomon", () -> new BabyDigimonItem(new Item.Properties().stacksTo(16).fireResistant(), TDEntities.PUYOMON));

    public static final RegistryObject<Item> CONOMON = BABIES.register("conomon", () -> new BabyDigimonItem(new Item.Properties().stacksTo(16).fireResistant(), TDEntities.COCOMON));
    public static final RegistryObject<Item> POYOMON = BABIES.register("poyomon", () -> new BabyDigimonItem(new Item.Properties().stacksTo(16).fireResistant(), TDEntities.POYOMON));

    public static final RegistryObject<Item> BUBBMON = BABIES.register("bubbmon", () -> new BabyDigimonItem(new Item.Properties().stacksTo(16).fireResistant(), TDEntities.BUBBMON));

    public static final RegistryObject<Item> PUNIMON = BABIES.register("punimon", () -> new BabyDigimonItem(new Item.Properties().stacksTo(16).fireResistant(), TDEntities.PUNIMON));

    public static final RegistryObject<Item> DOKIMON = BABIES.register("dokimon", () -> new BabyDigimonItem(new Item.Properties().stacksTo(16).fireResistant(), TDEntities.DOKIMON));

    public static final RegistryObject<Item> NYOKIMON = BABIES.register("nyokimon", () -> new BabyDigimonItem(new Item.Properties().stacksTo(16).fireResistant(), TDEntities.NYOKIMON));

    public static final RegistryObject<Item> KIIMON = BABIES.register("kiimon", () -> new BabyDigimonItem(new Item.Properties().stacksTo(16).fireResistant(), TDEntities.KEEMON));
    public static final RegistryObject<Item> ZURUMON = BABIES.register("zurumon", () -> new BabyDigimonItem(new Item.Properties().stacksTo(16).fireResistant(), TDEntities.ZURUMON));

    public static final RegistryObject<Item> SUNAMON = BABIES.register("sunamon", () -> new BabyDigimonItem(new Item.Properties().stacksTo(16).fireResistant(), TDEntities.SANDMON));
 }

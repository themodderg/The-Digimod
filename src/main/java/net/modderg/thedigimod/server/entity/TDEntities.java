package net.modderg.thedigimod.server.entity;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import net.modderg.thedigimod.TheDigiMod;
import net.modderg.thedigimod.server.item.BabyDigimonItems;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

@SuppressWarnings({"unused","SpellCheckingInspection"})
public class TDEntities {

    public static void register(IEventBus bus) {
        DIGIMONS.register(bus);
        init();
    }

    public static DeferredRegister<EntityType<?>> DIGIMONS = DeferredRegister.create(ForgeRegistries.ENTITY_TYPES, TheDigiMod.MOD_ID);

    public static Map<String, RegistryObject<EntityType<?>>> digimonMap;

    public static void init() {

        List<RegistryObject<EntityType<?>>> digimonList = DIGIMONS.getEntries().stream().toList();
        List<String> digimonNameList = DIGIMONS.getEntries().stream().map(e -> e.getId().getPath()).toList();

        digimonMap = IntStream.range(0, digimonNameList.size())
                .boxed()
                .collect(Collectors.toMap(digimonNameList::get, digimonList::get));
    }
    
    public static final RegistryObject<EntityType<DigimonEntity>> BOTAMON = DIGIMONS.register("botamon",
            () -> EntityType.Builder.<DigimonEntity>of((type, world) -> new DigimonEntity(type, world)
                                    .setBabyDrops(BabyDigimonItems.BOTAMON)
                                    .setAnimations("idle6", "sit7", "walk4", null, "attack2", "shoot4")
                            , MobCategory.CREATURE)
                    .sized(0.8f, 0.8f)
                    .build(new ResourceLocation(TheDigiMod.MOD_ID, "botamon").toString()));

    public static final RegistryObject<EntityType<DigimonEntity>> ZURUMON = DIGIMONS.register("zurumon",
            () -> EntityType.Builder.<DigimonEntity>of((type, world) -> new DigimonEntity(type, world)
                                    .setBabyDrops(BabyDigimonItems.ZURUMON)
                                    .setAnimations("idle6", "sit7", "walk8", null, "attack2", "shoot4")
                            , MobCategory.CREATURE)
                    .sized(0.8f, 0.8f)
                    .build(new ResourceLocation(TheDigiMod.MOD_ID, "zurumon").toString()));

    public static final RegistryObject<EntityType<DigimonEntity>> CHICOMON = DIGIMONS.register("chicomon",
            () -> EntityType.Builder.<DigimonEntity>of((type, world) -> new DigimonEntity(type, world)
                                    .setBabyDrops(BabyDigimonItems.BOTAMON)
                                    .setAnimations("idle6", "sit7", "walk4", null, "attack2", "shoot4")
                            , MobCategory.CREATURE)
                    .sized(0.8f, 0.8f)
                    .build(new ResourceLocation(TheDigiMod.MOD_ID, "chicomon").toString()));

    public static final RegistryObject<EntityType<DigimonEntity>> JYARIMON = DIGIMONS.register("jyarimon",
            () -> EntityType.Builder.<DigimonEntity>of((type, world) -> new FlyingDigimonEntity(type, world)
                                    .setBabyDrops(BabyDigimonItems.JYARIMON)
                                    .setAnimations("idle6", "sit7", "walk4", "fly3", "attack2", "shoot4")
                            , MobCategory.CREATURE)
                    .sized(0.8f, 0.8f)
                    .build(new ResourceLocation(TheDigiMod.MOD_ID, "jyarimon").toString()));

    public static final RegistryObject<EntityType<DigimonEntity>> PETITMON = DIGIMONS.register("petitmon",
            () -> EntityType.Builder.<DigimonEntity>of((type, world) -> new FlyingDigimonEntity(type, world)
                                    .setBabyDrops(BabyDigimonItems.PETITMON)
                                    .setAnimations("idle6", "sit7", "walk4", "fly6", "attack2", "shoot4")
                            , MobCategory.CREATURE)
                    .sized(0.8f, 0.8f)
                    .build(new ResourceLocation(TheDigiMod.MOD_ID, "petitmon").toString()));

    public static final RegistryObject<EntityType<DigimonEntity>> KEEMON = DIGIMONS.register("kiimon",
            () -> EntityType.Builder.<DigimonEntity>of((type, world) -> new DigimonEntity(type, world)
                                    .setBabyDrops(BabyDigimonItems.KIIMON)
                                    .setAnimations("idle6", "sit7", "walk4", null, "attack2", "shoot4")
                            , MobCategory.CREATURE)
                    .sized(0.8f, 0.8f)
                    .build(new ResourceLocation(TheDigiMod.MOD_ID, "kiimon").toString()));

    public static final RegistryObject<EntityType<DigimonEntity>> POYOMON = DIGIMONS.register("poyomon",
            () -> EntityType.Builder.<DigimonEntity>of((type, world) -> new DigimonEntity(type, world)
                                    .setBabyDrops(BabyDigimonItems.POYOMON)
                                    .setAnimations("idle6", "sit7", "walk4", null, "attack2", "shoot4")
                            , MobCategory.CREATURE)
                    .sized(0.8f, 0.8f)
                    .build(new ResourceLocation(TheDigiMod.MOD_ID, "poyomon").toString()));

    public static final RegistryObject<EntityType<DigimonEntity>> PIPMON = DIGIMONS.register("pipmon",
            () -> EntityType.Builder.<DigimonEntity>of((type, world) -> new DigimonEntity(type, world)
                                    .setBabyDrops(BabyDigimonItems.DATIRIMON)
                                    .setAnimations("idle6", "sit7", "walk7", null, "attack2", "shoot4")
                            , MobCategory.CREATURE)
                    .sized(0.8f, 0.8f)
                    .build(new ResourceLocation(TheDigiMod.MOD_ID, "pipmon").toString()));

    public static final RegistryObject<EntityType<DigimonEntity>> PUYOMON = DIGIMONS.register("puyomon",
            () -> EntityType.Builder.<DigimonEntity>of((type, world) -> new SwimmerDigimonEntity(type, world)
                                    .setBabyDrops(BabyDigimonItems.PUYOMON)
                                    .setAnimations("idle6", "sit7", "walk4", "swim", "attack2", "shoot4")
                            , MobCategory.CREATURE)
                    .sized(0.8f, 0.8f)
                    .build(new ResourceLocation(TheDigiMod.MOD_ID, "puyomon").toString()));

    public static final RegistryObject<EntityType<DigimonEntity>> DOKIMON = DIGIMONS.register("dokimon",
            () -> EntityType.Builder.<DigimonEntity>of((type, world) -> new DigimonEntity(type, world)
                                    .setBabyDrops(BabyDigimonItems.DOKIMON)
                                    .setAnimations("idle6", "sit7", "walk4", null, "attack2", "shoot4")
                            , MobCategory.CREATURE)
                    .sized(0.8f, 0.8f)
                    .build(new ResourceLocation(TheDigiMod.MOD_ID, "dokimon").toString()));

    public static final RegistryObject<EntityType<DigimonEntity>> SANDMON = DIGIMONS.register("sandmon",
            () -> EntityType.Builder.<DigimonEntity>of((type, world) -> new DigimonEntity(type, world)
                                    .setBabyDrops(BabyDigimonItems.SUNAMON)
                                    .setAnimations("idle6", "sit7", "walk4", null, "attack2", "shoot4")
                            , MobCategory.CREATURE)
                    .sized(0.8f, 0.8f)
                    .build(new ResourceLocation(TheDigiMod.MOD_ID, "sandmon").toString()));

    public static final RegistryObject<EntityType<DigimonEntity>> BUBBMON = DIGIMONS.register("bubbmon",
            () -> EntityType.Builder.<DigimonEntity>of((type, world) -> new DigimonEntity(type, world)
                                    .setBabyDrops(BabyDigimonItems.BUBBMON)
                                    .setAnimations("idle6", "sit7", "walk4", null, "attack2", "shoot4")
                            , MobCategory.CREATURE)
                    .sized(0.8f, 0.8f)
                    .build(new ResourceLocation(TheDigiMod.MOD_ID, "bubbmon").toString()));

    public static final RegistryObject<EntityType<DigimonEntity>> PUNIMON = DIGIMONS.register("punimon",
            () -> EntityType.Builder.<DigimonEntity>of((type, world) -> new DigimonEntity(type, world)
                                    .setBabyDrops(BabyDigimonItems.PUNIMON)
                                    .setAnimations("idle6", "sit7", "walk4", null, "attack2", "shoot4")
                            , MobCategory.CREATURE)
                    .sized(0.8f, 0.8f)
                    .build(new ResourceLocation(TheDigiMod.MOD_ID, "punimon").toString()));

    public static final RegistryObject<EntityType<DigimonEntity>> COCOMON = DIGIMONS.register("cocomon",
            () -> EntityType.Builder.<DigimonEntity>of((type, world) -> new DigimonEntity(type, world)
                                    .setBabyDrops(BabyDigimonItems.CONOMON)
                                    .setAnimations("idle6", "sit7", "walk4", null, "attack2", "shoot4")
                            , MobCategory.CREATURE)
                    .sized(0.8f, 0.8f)
                    .build(new ResourceLocation(TheDigiMod.MOD_ID, "cocomon").toString()));

    public static final RegistryObject<EntityType<DigimonEntity>> NYOKIMON = DIGIMONS.register("nyokimon",
            () -> EntityType.Builder.<DigimonEntity>of((type, world) -> new DigimonEntity(type, world)
                                    .setBabyDrops(BabyDigimonItems.NYOKIMON)
                                    .setAnimations("idle6", "sit7", "walk4", null, "attack2", "shoot4")
                            , MobCategory.CREATURE)
                    .sized(0.8f, 0.8f)
                    .build(new ResourceLocation(TheDigiMod.MOD_ID, "nyokimon").toString()));

    public static final RegistryObject<EntityType<DigimonEntity>> KOROMON = DIGIMONS.register("koromon",
            () -> EntityType.Builder.<DigimonEntity>of((type, world) -> new DigimonEntity(type, world)
                                    .setBabyDrops(BabyDigimonItems.BOTAMON)
                                    .setAnimations("idle6", "sit7", "walk4", null, "attack2", "shoot4")
                            , MobCategory.CREATURE)
                    .sized(0.9f, 0.9f)
                    .build(new ResourceLocation(TheDigiMod.MOD_ID, "koromon").toString()));

    public static final RegistryObject<EntityType<DigimonEntity>> PAGUMON = DIGIMONS.register("pagumon",
            () -> EntityType.Builder.<DigimonEntity>of((type, world) -> new DigimonEntity(type, world)
                                    .setBabyDrops(BabyDigimonItems.ZURUMON)
                                    .setAnimations("idle6", "sit7", "walk4", null, "attack2", "shoot4")
                            , MobCategory.CREATURE)
                    .sized(0.9f, 0.9f)
                    .build(new ResourceLocation(TheDigiMod.MOD_ID, "pagumon").toString()));

    public static final RegistryObject<EntityType<DigimonEntity>> CHIBIMON = DIGIMONS.register("chibimon",
            () -> EntityType.Builder.<DigimonEntity>of((type, world) -> new DigimonEntity(type, world)
                                    .setBabyDrops(BabyDigimonItems.CHICOMON)
                                    .setAnimations("idle5", "sit7", "walk7", null, "attack8", null)
                            , MobCategory.CREATURE)
                    .sized(0.9f, 1.2f)
                    .build(new ResourceLocation(TheDigiMod.MOD_ID, "chibimon").toString()));

    public static final RegistryObject<EntityType<DigimonEntity>> MOCHIMON = DIGIMONS.register("mochimon",
            () -> EntityType.Builder.<DigimonEntity>of((type, world) -> new DigimonEntity(type, world).setBabyDrops(BabyDigimonItems.BUBBMON)
                                    .setAnimations("idle6", "sit7", "walk8", null, "attack2", "shoot4")
                            , MobCategory.CREATURE)
                    .sized(0.9f, 0.9f)
                    .build(new ResourceLocation(TheDigiMod.MOD_ID, "mochimon").toString()));

    public static final RegistryObject<EntityType<DigimonEntity>> TSUNOMON = DIGIMONS.register("tsunomon",
            () -> EntityType.Builder.<DigimonEntity>of((type, world) -> new DigimonEntity(type, world).setBabyDrops(BabyDigimonItems.PUNIMON)
                                    .setAnimations("idle6", "sit7", "walk4", null, "attack2", "shoot4")
                            , MobCategory.CREATURE)
                    .sized(0.9f, 0.9f)
                    .build(new ResourceLocation(TheDigiMod.MOD_ID, "tsunomon").toString()));

    public static final RegistryObject<EntityType<DigimonEntity>> GIGIMON = DIGIMONS.register("gigimon",
            () -> EntityType.Builder.<DigimonEntity>of((type, world) -> new DigimonEntity(type, world).setBabyDrops(BabyDigimonItems.JYARIMON)
                                    .setAnimations("idle6", "sit7", "walk4", null, "attack2", "shoot4")
                            , MobCategory.CREATURE)
                    .sized(0.9f, 0.9f)
                    .build(new ResourceLocation(TheDigiMod.MOD_ID, "gigimon").toString()));

    public static final RegistryObject<EntityType<DigimonEntity>> BABYDMON = DIGIMONS.register("babydmon",
            () -> EntityType.Builder.<DigimonEntity>of((type, world) -> new FlyingDigimonEntity(type, world).setBabyDrops(BabyDigimonItems.PETITMON)
                                    .setAnimations("idle6", "sit7", "walk4", "fly7", "attack2", "shoot4")
                            , MobCategory.CREATURE)
                    .sized(0.9f, 0.9f)
                    .build(new ResourceLocation(TheDigiMod.MOD_ID, "babydmon").toString()));

    public static final RegistryObject<EntityType<DigimonEntity>> PUYOYOMON = DIGIMONS.register("puyoyomon",
            () -> EntityType.Builder.<DigimonEntity>of((type, world) -> new SwimmerDigimonEntity(type, world).setBabyDrops(BabyDigimonItems.PUYOMON)
                                    .setAnimations("idle6", "sit7", "walk4", "swim", "attack2", "shoot4")
                            , MobCategory.CREATURE)
                    .sized(0.9f, 0.9f)
                    .build(new ResourceLocation(TheDigiMod.MOD_ID, "puyoyomon").toString()));

    public static final RegistryObject<EntityType<DigimonEntity>> BIBIMON = DIGIMONS.register("bibimon",
            () -> EntityType.Builder.<DigimonEntity>of((type, world) -> new DigimonEntity(type, world).setBabyDrops(BabyDigimonItems.DOKIMON)
                                    .setAnimations("idle6", "sit7", "walk4", null, "attack2", "shoot4")
                            , MobCategory.CREATURE)
                    .sized(0.9f, 0.9f)
                    .build(new ResourceLocation(TheDigiMod.MOD_ID, "bibimon").toString()));

    public static final RegistryObject<EntityType<DigimonEntity>> YOKOMON = DIGIMONS.register("yokomon",
            () -> EntityType.Builder.<DigimonEntity>of((type, world) -> new DigimonEntity(type, world).setBabyDrops(BabyDigimonItems.NYOKIMON)
                                    .setAnimations("idle6", "sit7", "walk4", null, "attack2", "shoot4")
                            , MobCategory.CREATURE)
                    .sized(0.9f, 0.9f)
                    .build(new ResourceLocation(TheDigiMod.MOD_ID, "yokomon").toString()));

    public static final RegistryObject<EntityType<DigimonEntity>> YARMON = DIGIMONS.register("keemon",
            () -> EntityType.Builder.<DigimonEntity>of((type, world) -> new DigimonEntity(type, world).setBabyDrops(BabyDigimonItems.KIIMON)
                                    .setAnimations("idle6", "sit7", "walk4", null, "attack2", "shoot4")
                            , MobCategory.CREATURE)
                    .sized(0.9f, 0.9f)
                    .build(new ResourceLocation(TheDigiMod.MOD_ID, "keemon").toString()));

    public static final RegistryObject<EntityType<DigimonEntity>> TOKOMON = DIGIMONS.register("tokomon",
            () -> EntityType.Builder.<DigimonEntity>of((type, world) -> new DigimonEntity(type, world).setBabyDrops(BabyDigimonItems.POYOMON)
                                    .setAnimations("idle6", "sit7", "walk4", null, "attack2", "shoot4")
                            , MobCategory.CREATURE)
                    .sized(0.9f, 0.9f)
                    .build(new ResourceLocation(TheDigiMod.MOD_ID, "tokomon").toString()));

    public static final RegistryObject<EntityType<DigimonEntity>> GOROMON = DIGIMONS.register("goromon",
            () -> EntityType.Builder.<DigimonEntity>of((type, world) -> new DigimonEntity(type, world).setBabyDrops(BabyDigimonItems.SUNAMON)
                                    .setAnimations("idle6", "sit7", "walk4", null, "attack2", "shoot4")
                            , MobCategory.CREATURE)
                    .sized(0.9f, 0.9f)
                    .build(new ResourceLocation(TheDigiMod.MOD_ID, "goromon").toString()));

    public static final RegistryObject<EntityType<DigimonEntity>> CHOCOMON = DIGIMONS.register("chocomon",
            () -> EntityType.Builder.<DigimonEntity>of((type, world) -> new DigimonEntity(type, world).setBabyDrops(BabyDigimonItems.CONOMON)
                                    .setAnimations("idle6", "sit7", "walk4", null, "attack2", "shoot4")
                            , MobCategory.CREATURE)
                    .sized(0.9f, 0.9f)
                    .build(new ResourceLocation(TheDigiMod.MOD_ID, "chocomon").toString()));

    public static final RegistryObject<EntityType<DigimonEntity>> CHAPMON = DIGIMONS.register("chapmon",
            () -> EntityType.Builder.<DigimonEntity>of((type, world) -> new DigimonEntity(type, world).setBabyDrops(BabyDigimonItems.DATIRIMON)
                                    .setAnimations("idle6", "sit7", "walk4", null, "attack2", "shoot4")
                            , MobCategory.CREATURE)
                    .sized(0.9f, 0.9f)
                    .build(new ResourceLocation(TheDigiMod.MOD_ID, "chapmon").toString()));

    public static final RegistryObject<EntityType<DigimonEntity>> KAMEMON = DIGIMONS.register("kamemon",
            () -> EntityType.Builder.<DigimonEntity>of((type, world) -> new DigimonEntity(type, world).setBabyDrops(BabyDigimonItems.DATIRIMON)
                                    .setAnimations("idle3", null, "walk7", null, "attack8", null)
                            , MobCategory.CREATURE)
                    .sized(0.75f, 1.5f)
                    .build(new ResourceLocation(TheDigiMod.MOD_ID, "kamemon").toString()));

    public static final RegistryObject<EntityType<DigimonEntity>> GAWAPPAMON = DIGIMONS.register("gawappamon",
            () -> EntityType.Builder.<DigimonEntity>of((type, world) -> new DigimonEntity(type, world).setBabyDrops(BabyDigimonItems.DATIRIMON)
                                    .setAnimations("idle8", "sit6", "walk7", null, "attack8", "shoot5")
                            , MobCategory.CREATURE)
                    .sized(1.0f, 2.2f)
                    .build(new ResourceLocation(TheDigiMod.MOD_ID, "gawappamon").toString()));

    public static final RegistryObject<EntityType<DigimonEntity>> NUMEMON = DIGIMONS.register("numemon",
            () -> EntityType.Builder.<DigimonEntity>of((type, world) -> new DigimonEntity(type, world)
                                    .setMountDigimon(-0.3d)
                                    .setBabyDrops(
                                            BabyDigimonItems.BOTAMON, BabyDigimonItems.DOKIMON, BabyDigimonItems.POYOMON, BabyDigimonItems.SUNAMON,
                                            BabyDigimonItems.CONOMON, BabyDigimonItems.JYARIMON, BabyDigimonItems.PUNIMON, BabyDigimonItems.PETITMON)
                                    .setAnimations("idle3", "sit7", "walk8", null, "attack2", "shoot4")
                            , MobCategory.CREATURE)
                    .sized(1f, 1.7f)
                    .build(new ResourceLocation(TheDigiMod.MOD_ID, "numemon").toString()));

    public static final RegistryObject<EntityType<DigimonEntity>> DOGGYMON = DIGIMONS.register("doggymon",
            () -> EntityType.Builder.<DigimonEntity>of((type, world) -> new DigimonEntity(type, world)
                                    .setMountDigimon(-0.3d)
                                    .setBabyDrops(
                                            BabyDigimonItems.BOTAMON, BabyDigimonItems.DOKIMON, BabyDigimonItems.POYOMON, BabyDigimonItems.SUNAMON,
                                            BabyDigimonItems.CONOMON, BabyDigimonItems.JYARIMON, BabyDigimonItems.PUNIMON, BabyDigimonItems.PETITMON)
                                    .setAnimations("idle9", "sit3", "walk13", null, "attack6", null)
                            , MobCategory.CREATURE)
                    .sized(1f, 1.7f)
                    .build(new ResourceLocation(TheDigiMod.MOD_ID, "doggymon").toString()));

    public static final RegistryObject<EntityType<DigimonEntity>> SCUMON = DIGIMONS.register("scumon",
            () -> EntityType.Builder.<DigimonEntity>of((type, world) -> new DigimonEntity(type, world)
                                    .setMountDigimon(-0.3d)
                                    .setBabyDrops(BabyDigimonItems.ZURUMON)
                                    .setAnimations("idle3", "sit2", "walk14", null, "attack12", "shoot12")
                            , MobCategory.CREATURE)
                    .sized(1f, 1.7f)
                    .build(new ResourceLocation(TheDigiMod.MOD_ID, "scumon").toString()));

    public static final RegistryObject<EntityType<DigimonEntity>> VEGIEMON = DIGIMONS.register("vegiemon",
            () -> EntityType.Builder.<DigimonEntity>of((type, world) -> new DigimonEntity(type, world)
                                    .setMountDigimon(-0.3d)
                                    .setBabyDrops(BabyDigimonItems.ZURUMON)
                                    .setAnimations("idle6", "sit2", "walk12", null, "attack7", "attack12")
                            , MobCategory.CREATURE)
                    .sized(1f, 1.7f)
                    .build(new ResourceLocation(TheDigiMod.MOD_ID, "vegiemon").toString()));

    public static final RegistryObject<EntityType<DigimonEntity>> RAREMON = DIGIMONS.register("raremon",
            () -> EntityType.Builder.<DigimonEntity>of((type, world) -> new DigimonEntity(type, world)
                                    .setBabyDrops(BabyDigimonItems.ZURUMON)
                                    .setAnimations("idle6", "sit2", "walk8", null, "attack14", "shoot4")
                            , MobCategory.CREATURE)
                    .sized(1.5f, 1.75f)
                    .build(new ResourceLocation(TheDigiMod.MOD_ID, "raremon").toString()));

    public static final RegistryObject<EntityType<DigimonEntity>> KARATUKINUMEMON = DIGIMONS.register("karatukinumemon",
            () -> EntityType.Builder.<DigimonEntity>of((type, world) -> new SwimmerDigimonEntity(type, world)
                                    .setMountDigimon(-0.5d)
                                    .setBabyDrops(BabyDigimonItems.PUYOMON, BabyDigimonItems.DATIRIMON)
                                    .setAnimations("idle3", "sit7", "walk8", "fly6", "attack2", "shoot4")
                            , MobCategory.CREATURE)
                    .sized(1f, 1.7f)
                    .build(new ResourceLocation(TheDigiMod.MOD_ID, "karatukinumemon").toString()));

    public static final RegistryObject<EntityType<DigimonEntity>> AGUMON = DIGIMONS.register("agumon",
            () -> EntityType.Builder.<DigimonEntity>of((type, world) -> new DigimonEntity(type, world)
                                    .setBabyDrops(BabyDigimonItems.BOTAMON)
                                    .setAnimations("idle11", "sit3", "walk5", null, null, "attack13")
                                    .setDigitronEvo("agumonblack")
                            , MobCategory.CREATURE)
                    .sized(0.75f, 1.5f)
                    .build(new ResourceLocation(TheDigiMod.MOD_ID, "agumon").toString()));

    public static final RegistryObject<EntityType<DigimonEntity>> TYUMON = DIGIMONS.register("tyumon",
            () -> EntityType.Builder.<DigimonEntity>of((type, world) -> new DigimonEntity(type, world)
                                    .setBabyDrops(BabyDigimonItems.ZURUMON)
                                    .setAnimations("idle10", null, "walk12", null, "attack8", "shoot5")
                                    .setDigitronEvo("tyumon")
                            , MobCategory.CREATURE)
                    .sized(0.75f, 1.5f)
                    .build(new ResourceLocation(TheDigiMod.MOD_ID, "agumon").toString()));

    public static final RegistryObject<EntityType<DigimonEntity>> AGUMONBLACK = DIGIMONS.register("agumonblack",
            () -> EntityType.Builder.<DigimonEntity>of((type, world) -> new DigimonEntity(type, world)
                                    .setBabyDrops(BabyDigimonItems.BOTAMON)
                                    .setAnimations("idle11", "sit3", "walk5", null, null, "attack13")
                            , MobCategory.CREATURE)
                    .sized(0.75f, 1.5f)
                    .build(new ResourceLocation(TheDigiMod.MOD_ID, "agumonblack").toString()));

    public static final RegistryObject<EntityType<DigimonEntity>> VMON = DIGIMONS.register("vmon",
            () -> EntityType.Builder.<DigimonEntity>of((type, world) -> new DigimonEntity(type, world)
                                    .setBabyDrops(BabyDigimonItems.CHICOMON)
                                    .setAnimations("idle8", null, "walk9", null, "attack12", null)
                                    .setDigitronEvo("vmon")
                            , MobCategory.CREATURE)
                    .sized(0.75f, 1.5f)
                    .build(new ResourceLocation(TheDigiMod.MOD_ID, "vmon").toString()));

    public static final RegistryObject<EntityType<DigimonEntity>> TYRANNOMON = DIGIMONS.register("tyrannomon",
            () -> EntityType.Builder.<DigimonEntity>of((type, world) -> new DigimonEntity(type, world)
                                    .setMountDigimon(0.2)
                                    .setBabyDrops(BabyDigimonItems.BOTAMON)
                                    .setAnimations("idle9", "sit6", "walk9", null, "attack7", null)
                                    .setDigitronEvo("darktyrannomon")
                            , MobCategory.CREATURE)
                    .sized(1.0f, 2.2f)
                    .build(new ResourceLocation(TheDigiMod.MOD_ID, "tyrannomon").toString()));

    public static final RegistryObject<EntityType<DigimonEntity>> FLARERIZAMON = DIGIMONS.register("flarerizamon",
            () -> EntityType.Builder.<DigimonEntity>of((type, world) -> new DigimonEntity(type, world)

                                    .setBabyDrops(BabyDigimonItems.BOTAMON, BabyDigimonItems.SUNAMON)
                                    .setAnimations("idle7", "sit5", "walk9", null, "attack6", "attack6")
                                    .setDigitronEvo("darklizardmon")
                            , MobCategory.CREATURE)
                    .sized(1.0f, 2.0f)
                    .build(new ResourceLocation(TheDigiMod.MOD_ID, "flarerizamon").toString()));

    public static final RegistryObject<EntityType<DigimonEntity>> GREYMON = DIGIMONS.register("greymon",
            () -> EntityType.Builder.<DigimonEntity>of((type, world) -> new DigimonEntity(type, world)
                                    .setMountDigimon(0.25d)
                                    .setBabyDrops(BabyDigimonItems.BOTAMON)
                                    .setAnimations("idle5", "sit4", "walk7", null, null, "attack6")
                                    .setDigitronEvo("greymonvirus")
                            , MobCategory.CREATURE)
                    .sized(1.0f, 2.50f)
                    .build(new ResourceLocation(TheDigiMod.MOD_ID, "greymon").toString()));

    public static final RegistryObject<EntityType<DigimonEntity>> VEEDRAMON = DIGIMONS.register("veedramon",
            () -> EntityType.Builder.<DigimonEntity>of((type, world) -> new DigimonEntity(type, world)
                                    .setBabyDrops(BabyDigimonItems.BOTAMON, BabyDigimonItems.CHICOMON)
                                    .setAnimations("idle3", null, "walk7", null, null, "attack6")
                            , MobCategory.CREATURE)
                    .sized(1.0f, 2.50f)
                    .build(new ResourceLocation(TheDigiMod.MOD_ID, "veedramon").toString()));

    public static final RegistryObject<EntityType<DigimonEntity>> XVMON = DIGIMONS.register("xvmon",
            () -> EntityType.Builder.<DigimonEntity>of((type, world) -> new DigimonEntity(type, world)
                                    .setBabyDrops(BabyDigimonItems.CHICOMON)
                                    .setAnimations("idle8", "sit5", "walk9", null, "attack13", null)
                            , MobCategory.CREATURE)
                    .sized(1.0f, 2.50f)
                    .build(new ResourceLocation(TheDigiMod.MOD_ID, "xvmon").toString()));

    public static final RegistryObject<EntityType<DigimonEntity>> FLADRAMON = DIGIMONS.register("fladramon",
            () -> EntityType.Builder.<DigimonEntity>of((type, world) -> new DigimonEntity(type, world)
                                    .setBabyDrops(BabyDigimonItems.CHICOMON)
                                    .setAnimations("idle7", "sit6", "walk11", null, "attack5", "shoot5")
                            , MobCategory.CREATURE)
                    .sized(1.0f, 2.50f)
                    .build(new ResourceLocation(TheDigiMod.MOD_ID, "fladramon").toString()));

    public static final RegistryObject<EntityType<DigimonEntity>> LIGHDRAMON = DIGIMONS.register("lighdramon",
            () -> EntityType.Builder.<DigimonEntity>of((type, world) -> new DigimonEntity(type, world)
                                    .setMountDigimon(-0.6)
                                    .setBabyDrops(BabyDigimonItems.CHICOMON)
                                    .setAnimations("idle5", "sit11", "walk7", null, "attack3", null)
                            , MobCategory.CREATURE)
                    .sized(1.5f, 1.75f)
                    .build(new ResourceLocation(TheDigiMod.MOD_ID, "lighdramon").toString()));

    public static final RegistryObject<EntityType<DigimonEntity>> TUSKMON = DIGIMONS.register("tuskmon",
            () -> EntityType.Builder.<DigimonEntity>of((type, world) -> new DigimonEntity(type, world)
                                    .setMountDigimon(-0.4d)
                                    .setBabyDrops(BabyDigimonItems.BOTAMON)
                                    .setAnimations("idle9", "sit6", "walk7", null, "attack6", null)
                                    .setDigitronEvo("tuskmon")
                            , MobCategory.CREATURE)
                    .sized(1.0f, 2.50f)
                    .build(new ResourceLocation(TheDigiMod.MOD_ID, "tuskmon").toString()));

    public static final RegistryObject<EntityType<DigimonEntity>> DARKLIZARDMON = DIGIMONS.register("darklizardmon",
            () -> EntityType.Builder.<DigimonEntity>of((type, world) -> new DigimonEntity(type, world)
                                    .setBabyDrops(BabyDigimonItems.BOTAMON)
                                    .setAnimations("idle7", "sit5", "walk9", null, "attack6", "attack6")
                            , MobCategory.CREATURE)
                    .sized(1.0f, 2.0f)
                    .build(new ResourceLocation(TheDigiMod.MOD_ID, "darklizardmon").toString()));

    public static final RegistryObject<EntityType<DigimonEntity>> GREYMONVIRUS = DIGIMONS.register("greymonvirus",
            () -> EntityType.Builder.<DigimonEntity>of((type, world) -> new DigimonEntity(type, world)
                                    .setMountDigimon(0.25d)
                                    .setBabyDrops(BabyDigimonItems.BOTAMON)
                                    .setAnimations("idle5", "sit4", "walk7", null, null, "attack6")
                            , MobCategory.CREATURE)
                    .sized(1.0f, 2.50f)
                    .build(new ResourceLocation(TheDigiMod.MOD_ID, "greymonvirus").toString()));

    public static final RegistryObject<EntityType<DigimonEntity>> DARKTYRANNOMON = DIGIMONS.register("darktyrannomon",
            () -> EntityType.Builder.<DigimonEntity>of((type, world) -> new DigimonEntity(type, world)
                                    .setMountDigimon(0.2)
                                    .setBabyDrops(BabyDigimonItems.BOTAMON)
                                    .setAnimations("idle9", "sit6", "walk9", null, "attack7", null)
                            , MobCategory.CREATURE)
                    .sized(1.0f, 2.2f)
                    .build(new ResourceLocation(TheDigiMod.MOD_ID, "darktyrannomon").toString()));

    public static final RegistryObject<EntityType<DigimonEntity>> DEVIDRAMON = DIGIMONS.register("devidramon",
            () -> EntityType.Builder.<DigimonEntity>of((type, world) -> new FlyingDigimonEntity(type, world)
                                    .setBabyDrops(BabyDigimonItems.JYARIMON)
                                    .setAnimations("idle8", "sit6", "walk9", "fly6", "attack13", "shoot7")
                            , MobCategory.CREATURE)
                    .sized(1.0f, 2.2f)
                    .build(new ResourceLocation(TheDigiMod.MOD_ID, "devidramon").toString()));

    public static final RegistryObject<EntityType<DigimonEntity>> GARGOMON = DIGIMONS.register("gargomon",
            () -> EntityType.Builder.<DigimonEntity>of((type, world) -> new FlyingDigimonEntity(type, world)
                                    .setBabyDrops(BabyDigimonItems.CHICOMON)
                                    .setAnimations("idle8", "sit4", "walk10", "fly4", "attack13", null)
                                    .setDigitronEvo("devidramon")
                            , MobCategory.CREATURE)
                    .sized(1.0f, 2.2f)
                    .build(new ResourceLocation(TheDigiMod.MOD_ID, "gargomon").toString()));

    public static final RegistryObject<EntityType<DigimonEntity>> TENTOMON = DIGIMONS.register("tentomon",
            () -> EntityType.Builder.<DigimonEntity>of((type, world) -> new DigimonEntity(type, world)
                                    .setBabyDrops(BabyDigimonItems.BUBBMON)
                                    .setAnimations("idle10", "sit3", "walk7", null, "attack11", "shoot8")
                            , MobCategory.CREATURE)
                    .sized(0.75f, 1.50f)
                    .build(new ResourceLocation(TheDigiMod.MOD_ID, "tentomon").toString()));

    public static final RegistryObject<EntityType<DigimonEntity>> KUWAGAMON = DIGIMONS.register("kuwagamon",
            () -> EntityType.Builder.<DigimonEntity>of((type, world) -> new FlyingDigimonEntity(type, world)
                                    .setMountDigimon(0)
                                    .setBabyDrops(BabyDigimonItems.BUBBMON)
                                    .setAnimations("idle3", "sit6", "walk9", "fly7", "attack6", null)
                            , MobCategory.CREATURE)
                    .sized(1.0f, 2f)
                    .build(new ResourceLocation(TheDigiMod.MOD_ID, "kuwagamon").toString()));

    public static final RegistryObject<EntityType<DigimonEntity>> KUNEMON = DIGIMONS.register("kunemon",
            () -> EntityType.Builder.<DigimonEntity>of((type, world) -> new DigimonEntity(type, world)
                                    .setBabyDrops(BabyDigimonItems.BUBBMON)
                                    .setAnimations("idle3", "sit2", "walk8", null, "attack3", null)
                            , MobCategory.CREATURE)
                    .sized(1.50f, 1.55f)
                    .build(new ResourceLocation(TheDigiMod.MOD_ID, "kunemon").toString()));

    public static final RegistryObject<EntityType<DigimonEntity>> ROACHMON = DIGIMONS.register("roachmon",
            () -> EntityType.Builder.<DigimonEntity>of((type, world) -> new DigimonEntity(type, world)
                                    .setBabyDrops(BabyDigimonItems.BUBBMON)
                                    .setAnimations("idle8", "sit3", "walk9", null, "attack5", "attack")
                            , MobCategory.CREATURE)
                    .sized(1.0f, 2f)
                    .build(new ResourceLocation(TheDigiMod.MOD_ID, "roachmon").toString()));

    public static final RegistryObject<EntityType<DigimonEntity>> FLYMON = DIGIMONS.register("flymon",
            () -> EntityType.Builder.<DigimonEntity>of((type, world) -> new FlyingDigimonEntity(type, world)
                                    .setMountDigimon(-0.25)
                                    .setBabyDrops(BabyDigimonItems.BUBBMON)
                                    .setAnimations("idle3", null, "walk9", "fly7", "attack6", null)
                            , MobCategory.CREATURE)
                    .sized(1.5f, 1.75f)
                    .build(new ResourceLocation(TheDigiMod.MOD_ID, "flymon").toString()));

    public static final RegistryObject<EntityType<DigimonEntity>> KABUTERIMON = DIGIMONS.register("kabuterimon",
            () -> EntityType.Builder.<DigimonEntity>of((type, world) -> new FlyingDigimonEntity(type, world)
                                    .setMountDigimon(0)
                                    .setBabyDrops(BabyDigimonItems.BUBBMON)
                                    .setAnimations("idle3", "sit6", "walk7", "fly7", "attack5", null)
                            , MobCategory.CREATURE)
                    .sized(1.0f, 2.50f)
                    .build(new ResourceLocation(TheDigiMod.MOD_ID, "kabuterimon").toString()));

    public static final RegistryObject<EntityType<DigimonEntity>> BEARMON = DIGIMONS.register("bearmon",
            () -> EntityType.Builder.<DigimonEntity>of((type, world) -> new DigimonEntity(type, world)
                                    .setBabyDrops(BabyDigimonItems.PUNIMON)
                                    .setAnimations("idle3", "sit", "walk7", null, "attack7", "shoot5")
                            , MobCategory.CREATURE)
                    .sized(1f, 1.5f)
                    .build(new ResourceLocation(TheDigiMod.MOD_ID, "bearmon").toString()));

    public static final RegistryObject<EntityType<DigimonEntity>> GRIZZLYMON = DIGIMONS.register("grizzlymon",
            () -> EntityType.Builder.<DigimonEntity>of((type, world) -> new DigimonEntity(type, world)
                                    .setMountDigimon(0)
                                    .setBabyDrops(BabyDigimonItems.PUNIMON)
                                    .setAnimations("idle8", "sit10", "walk7", null, "attack3", "shoot6")
                            , MobCategory.CREATURE)
                    .sized(1.75f, 1.5f)
                    .build(new ResourceLocation(TheDigiMod.MOD_ID, "grizzlymon").toString()));

    public static final RegistryObject<EntityType<DigimonEntity>> CHAKMON = DIGIMONS.register("chakmon",
            () -> EntityType.Builder.<DigimonEntity>of((type, world) -> new DigimonEntity(type, world)
                                    .setBabyDrops(BabyDigimonItems.PUNIMON)
                                    .setAnimations("idle3", null, "walk7", null, "attack8", null)
                            , MobCategory.CREATURE)
                    .sized(1f, 1.5f)
                    .build(new ResourceLocation(TheDigiMod.MOD_ID, "chakmon").toString()));

    public static final RegistryObject<EntityType<DigimonEntity>> BLACKGAOGAMON = DIGIMONS.register("blackgaogamon",
            () -> EntityType.Builder.<DigimonEntity>of((type, world) -> new DigimonEntity(type, world)
                                    .setMountDigimon(0)
                                    .setBabyDrops(BabyDigimonItems.PUNIMON)
                                    .setAnimations("idle8", "sit11", "walk7", null, "attack3", "shoot6")
                            , MobCategory.CREATURE)
                    .sized(1.5f, 1.75f)
                    .build(new ResourceLocation(TheDigiMod.MOD_ID, "blackgaogamon").toString()));


    public static final RegistryObject<EntityType<DigimonEntity>> GABUMON = DIGIMONS.register("gabumon",
            () -> EntityType.Builder.<DigimonEntity>of((type, world) -> new DigimonEntity(type, world)
                                    .setBabyDrops(BabyDigimonItems.PUNIMON)
                                    .setAnimations("idle10", "sit3", "walk9", null, "attack13", "shoot8")
                                    .setDigitronEvo("blackgabumon")
                            , MobCategory.CREATURE)
                    .sized(1f, 1.5f)
                    .build(new ResourceLocation(TheDigiMod.MOD_ID, "gabumon").toString()));

    public static final RegistryObject<EntityType<DigimonEntity>> BLACKGABUMON = DIGIMONS.register("blackgabumon",
            () -> EntityType.Builder.<DigimonEntity>of((type, world) -> new DigimonEntity(type, world)
                                    .setBabyDrops(BabyDigimonItems.PUNIMON)
                                    .setAnimations("idle10", "sit3", "walk9", null, "attack13", "shoot8")
                            , MobCategory.CREATURE)
                    .sized(1f, 1.5f)
                    .build(new ResourceLocation(TheDigiMod.MOD_ID, "blackgabumon").toString()));

    public static final RegistryObject<EntityType<DigimonEntity>> GARURUMON = DIGIMONS.register("garurumon",
            () -> EntityType.Builder.<DigimonEntity>of((type, world) -> new DigimonEntity(type, world)
                                    .setMountDigimon(-0.15)
                                    .setBabyDrops(BabyDigimonItems.PUNIMON)
                                    .setDigitronEvo("garurumonblack")
                                    .setAnimations("idle8", "sit11", "walk7", null, "attack3", "shoot6")
                            , MobCategory.CREATURE)
                    .sized(1.75f, 1.5f)
                    .build(new ResourceLocation(TheDigiMod.MOD_ID, "garurumon").toString()));

    public static final RegistryObject<EntityType<DigimonEntity>> GARURUMONBLACK = DIGIMONS.register("garurumonblack",
            () -> EntityType.Builder.<DigimonEntity>of((type, world) -> new DigimonEntity(type, world)
                                    .setMountDigimon(-0.15)
                                    .setBabyDrops(BabyDigimonItems.PUNIMON)
                                    .setAnimations("idle8", "sit11", "walk7", null, "attack3", "shoot6")
                            , MobCategory.CREATURE)
                    .sized(1.75f, 1.5f)
                    .build(new ResourceLocation(TheDigiMod.MOD_ID, "garurumonblack").toString()));

    public static final RegistryObject<EntityType<DigimonEntity>> DOLURUMON = DIGIMONS.register("dolurumon",
            () -> EntityType.Builder.<DigimonEntity>of((type, world) -> new DigimonEntity(type, world)
                                    .setMountDigimon(-0.15)
                                    .setBabyDrops(BabyDigimonItems.PUNIMON)
                                    .setAnimations("idle9", "sit6", "walk7", null, "attack3", "shoot6")
                            , MobCategory.CREATURE)
                    .sized(1.75f, 1.5f)
                    .build(new ResourceLocation(TheDigiMod.MOD_ID, "dolurumon").toString()));

    public static final RegistryObject<EntityType<DigimonEntity>> DRIMOGEMON = DIGIMONS.register("drimogemon",
            () -> EntityType.Builder.<DigimonEntity>of((type, world) -> new DigimonEntity(type, world)
                                    .setBabyDrops(BabyDigimonItems.PUNIMON)
                                    .setAnimations("idle6", "sit2", "walk7", null, "attack3", "shoot3")
                            , MobCategory.CREATURE)
                    .sized(1.75f, 1.5f)
                    .build(new ResourceLocation(TheDigiMod.MOD_ID, "drimogemon").toString()));

    public static final RegistryObject<EntityType<DigimonEntity>> GUILMON = DIGIMONS.register("guilmon",
            () -> EntityType.Builder.<DigimonEntity>of((type, world) -> new DigimonEntity(type, world)
                                    .setBabyDrops(BabyDigimonItems.JYARIMON)
                                    .setAnimations("idle3", "sit3", "walk7", null, "attack7", "attack6")
                            , MobCategory.CREATURE)
                    .sized(1f, 1.75f)
                    .build(new ResourceLocation(TheDigiMod.MOD_ID, "guilmon").toString()));

    public static final RegistryObject<EntityType<DigimonEntity>> GROWLMON = DIGIMONS.register("growlmon",
            () -> EntityType.Builder.<DigimonEntity>of((type, world) -> new DigimonEntity(type, world)
                                    .setMountDigimon(-0.2)
                                    .setBabyDrops(BabyDigimonItems.JYARIMON)
                                    .setAnimations("idle9", "sit6", "walk9", null, null, null)
                                    .setDigitronEvo("blackgrowlmon")
                            , MobCategory.CREATURE)
                    .sized(1.50f, 2.50f)
                    .build(new ResourceLocation(TheDigiMod.MOD_ID, "growlmon").toString()));

    public static final RegistryObject<EntityType<DigimonEntity>> GROWLMONDATA = DIGIMONS.register("growlmondata",
            () -> EntityType.Builder.<DigimonEntity>of((type, world) -> new DigimonEntity(type, world)
                                    .setMountDigimon(-0.2)
                                    .setBabyDrops(BabyDigimonItems.JYARIMON, BabyDigimonItems.PETITMON)
                                    .setAnimations("idle9", "sit6", "walk9", null, null, null)
                            , MobCategory.CREATURE)
                    .sized(1.50f, 2.50f)
                    .build(new ResourceLocation(TheDigiMod.MOD_ID, "growlmondata").toString()));

    public static final RegistryObject<EntityType<DigimonEntity>> BLACKGROWLMON = DIGIMONS.register("blackgrowlmon",
            () -> EntityType.Builder.<DigimonEntity>of((type, world) -> new DigimonEntity(type, world)
                                    .setMountDigimon(-0.2)
                                    .setBabyDrops(BabyDigimonItems.JYARIMON, BabyDigimonItems.BOTAMON)
                                    .setAnimations("idle9", "sit6", "walk9", null, null, null)
                            , MobCategory.CREATURE)
                    .sized(1.50f, 2.50f)
                    .build(new ResourceLocation(TheDigiMod.MOD_ID, "blackgrowlmon").toString()));

    public static final RegistryObject<EntityType<DigimonEntity>> JELLYMON = DIGIMONS.register("jellymon",
            () -> EntityType.Builder.<DigimonEntity>of((type, world) -> new FlyingDigimonEntity(type, world)
                                    .setBabyDrops(BabyDigimonItems.PUYOMON)
                                    .setAnimations("idle3", null, "walk7", "float", "shoot5", "shoot5")
                            , MobCategory.CREATURE)
                    .sized(1f, 1.55f)
                    .build(new ResourceLocation(TheDigiMod.MOD_ID, "jellymon").toString()));

    public static final RegistryObject<EntityType<DigimonEntity>> TESLAJELLYMON = DIGIMONS.register("teslajellymon",
            () -> EntityType.Builder.<DigimonEntity>of((type, world) -> new FlyingDigimonEntity(type, world)
                                    .setBabyDrops(BabyDigimonItems.PUYOMON)
                            , MobCategory.CREATURE)
                    .sized(1.0f, 1.8f)
                    .build(new ResourceLocation(TheDigiMod.MOD_ID, "teslajellymon").toString()));

    public static final RegistryObject<EntityType<DigimonEntity>> OCTOMON = DIGIMONS.register("octomon",
            () -> EntityType.Builder.<DigimonEntity>of((type, world) -> new SwimmerDigimonEntity(type, world)
                                    .setMountDigimon(-0.2)
                                    .setBabyDrops(BabyDigimonItems.PUYOMON)
                                    .setAnimations("idle6", "sit2", "walk8", "swim", "attack9", "shoot3")
                            , MobCategory.CREATURE)
                    .sized(1f, 2f)
                    .build(new ResourceLocation(TheDigiMod.MOD_ID, "octomon").toString()));

    public static final RegistryObject<EntityType<DigimonEntity>> ARCHELOMON = DIGIMONS.register("archelomon",
            () -> EntityType.Builder.<DigimonEntity>of((type, world) -> new SwimmerDigimonEntity(type, world)
                                    .setBabyDrops(BabyDigimonItems.DATIRIMON)
                                    .setMountDigimon(0)
                                    .setAnimations("idle3", "sit2", "walk5", "swim2", "attack5", "shoot3")
                            , MobCategory.CREATURE)
                    .sized(1.5f, 1f)
                    .build(new ResourceLocation(TheDigiMod.MOD_ID, "archelomon").toString()));

    public static final RegistryObject<EntityType<DigimonEntity>> GESOMON = DIGIMONS.register("gesomon",
            () -> EntityType.Builder.<DigimonEntity>of((type, world) -> new SwimmerDigimonEntity(type, world)
                                    .setBabyDrops(BabyDigimonItems.PUYOMON)
                                    .setAnimations("idle6", "sit2", "walk8", "swim", "attack10", "shoot5")
                            , MobCategory.CREATURE)
                    .sized(1f, 2f)
                    .build(new ResourceLocation(TheDigiMod.MOD_ID, "gesomon").toString()));


    public static final RegistryObject<EntityType<DigimonEntity>> DRACOMON = DIGIMONS.register("dracomon",
            () -> EntityType.Builder.<DigimonEntity>of((type, world) -> new DigimonEntity(type, world)
                                    .setBabyDrops(BabyDigimonItems.PETITMON)
                                    .setAnimations("idle10", "sit3", "walk7", null, "attack12", "attack13")
                            , MobCategory.CREATURE)
                    .sized(1f, 1.5f)
                    .build(new ResourceLocation(TheDigiMod.MOD_ID, "dracomon").toString()));

    public static final RegistryObject<EntityType<DigimonEntity>> AIRDRAMON = DIGIMONS.register("airdramon",
            () -> EntityType.Builder.<DigimonEntity>of((type, world) -> new FlyingDigimonEntity(type, world)
                                    .setMountDigimon(-0.4)
                                    .setBabyDrops(BabyDigimonItems.PETITMON)
                                    .setAnimations("idle3", "sit2", "fly3", "fly2", null, "shoot5")
                            , MobCategory.CREATURE)
                    .sized(1.0f, 2f)
                    .build(new ResourceLocation(TheDigiMod.MOD_ID, "airdramon").toString()));

    public static final RegistryObject<EntityType<DigimonEntity>> COREDRAMONGREEN = DIGIMONS.register("coredramongreen",
            () -> EntityType.Builder.<DigimonEntity>of((type, world) -> new DigimonEntity(type, world)
                                    .setMountDigimon(0.15)
                                    .setBabyDrops(BabyDigimonItems.PETITMON)
                                    .setAnimations("idle3", "sit6", "walk9", null, "attack6", null)
                            , MobCategory.CREATURE)
                    .sized(1.0f, 2.35f)
                    .build(new ResourceLocation(TheDigiMod.MOD_ID, "coredramongreen").toString()));

    public static final RegistryObject<EntityType<DigimonEntity>> COREDRAMON = DIGIMONS.register("coredramon",
            () -> EntityType.Builder.<DigimonEntity>of((type, world) -> new DigimonEntity(type, world)
                                    .setMountDigimon(0.15)
                                    .setBabyDrops(BabyDigimonItems.PETITMON)
                                    .setAnimations("idle3", "sit6", "walk9", null, "attack6", null)
                            , MobCategory.CREATURE)
                    .sized(1.0f, 2.35f)
                    .build(new ResourceLocation(TheDigiMod.MOD_ID, "coredramon").toString()));


    public static final RegistryObject<EntityType<DigimonEntity>> PULSEMON = DIGIMONS.register("pulsemon",
            () -> EntityType.Builder.<DigimonEntity>of((type, world) -> new DigimonEntity(type, world)
                                    .setBabyDrops(BabyDigimonItems.DOKIMON)
                                    .setAnimations("idle10", null, "walk5", null, "attack7", "shoot2")
                            , MobCategory.CREATURE)
                    .sized(0.75f, 1.50f)
                    .build(new ResourceLocation(TheDigiMod.MOD_ID, "pulsemon").toString()));

    public static final RegistryObject<EntityType<DigimonEntity>> BULKMON = DIGIMONS.register("bulkmon",
            () -> EntityType.Builder.<DigimonEntity>of((type, world) -> new DigimonEntity(type, world)
                                    .setMountDigimon(-0.1d)
                                    .setBabyDrops(BabyDigimonItems.DOKIMON)
                                    .setAnimations("idle7", "sit5", "walk9", null, "attack7", null)
                            , MobCategory.CREATURE)
                    .sized(1.0f, 2.35f)
                    .build(new ResourceLocation(TheDigiMod.MOD_ID, "bulkmon").toString()));

    public static final RegistryObject<EntityType<DigimonEntity>> THUNDERBALLMON = DIGIMONS.register("thunderballmon",
            () -> EntityType.Builder.<DigimonEntity>of((type, world) -> new DigimonEntity(type, world)
                                    .setBabyDrops(BabyDigimonItems.DOKIMON)
                                    .setAnimations("idle9", "sit3", "walk5", null, null, "shoot5")
                            , MobCategory.CREATURE)
                    .sized(1f, 1.5f)
                    .build(new ResourceLocation(TheDigiMod.MOD_ID, "thunderballmon").toString()));

    public static final RegistryObject<EntityType<DigimonEntity>> NAMAKEMON = DIGIMONS.register("namakemon",
            () -> EntityType.Builder.<DigimonEntity>of((type, world) -> new DigimonEntity(type, world)
                                    .setBabyDrops(BabyDigimonItems.DOKIMON)
                                    .setAnimations("idle8", null, "walk7", null, "attack5", "shoot5")
                            , MobCategory.CREATURE)
                    .sized(1.0f, 2.50f)
                    .build(new ResourceLocation(TheDigiMod.MOD_ID, "namakemon").toString()));

    public static final RegistryObject<EntityType<DigimonEntity>> EXERMON = DIGIMONS.register("exermon",
            () -> EntityType.Builder.<DigimonEntity>of((type, world) -> new DigimonEntity(type, world)
                                    .setBabyDrops(BabyDigimonItems.DOKIMON)
                                    .setAnimations("idle8", "sit7", "walk8", null, "attack5", "shoot6")
                            , MobCategory.CREATURE)
                    .sized(1.0f, 2.50f)
                    .build(new ResourceLocation(TheDigiMod.MOD_ID, "exermon").toString()));

    public static final RegistryObject<EntityType<DigimonEntity>> RUNNERMON = DIGIMONS.register("runnermon",
            () -> EntityType.Builder.<DigimonEntity>of((type, world) -> new DigimonEntity(type, world)
                                    .setMountDigimon(0d)
                                    .setBabyDrops(BabyDigimonItems.DOKIMON)
                                    .setAnimations("idle9", "sit11", "walk7", null, "attack3", "shoot5")
                            , MobCategory.CREATURE)
                    .sized(1.5f, 1.75f)
                    .build(new ResourceLocation(TheDigiMod.MOD_ID, "runnermon").toString()));

    public static final RegistryObject<EntityType<DigimonEntity>> PIYOMON = DIGIMONS.register("piyomon",
            () -> EntityType.Builder.<DigimonEntity>of((type, world) -> new FlyingDigimonEntity(type, world)
                                    .setBabyDrops(BabyDigimonItems.NYOKIMON)
                                    .setAnimations("idle3", null, "walk7", "fly4", null, "shoot5")
                            , MobCategory.CREATURE)
                    .sized(1f, 1.75f)
                    .build(new ResourceLocation(TheDigiMod.MOD_ID, "piyomon").toString()));

    public static final RegistryObject<EntityType<DigimonEntity>> BIRDRAMON = DIGIMONS.register("birdramon",
            () -> EntityType.Builder.<DigimonEntity>of((type, world) -> new FlyingDigimonEntity(type, world)
                                    .setMountDigimon(-0.6)
                                    .setBabyDrops(BabyDigimonItems.NYOKIMON)
                                    .setDigitronEvo("saberdramon")
                                    .setAnimations("idle7", "sit6", "walk9", null, "attack6", "shoot5")
                            , MobCategory.CREATURE)
                    .sized(1.0f, 2.50f)
                    .build(new ResourceLocation(TheDigiMod.MOD_ID, "birdramon").toString()));

    public static final RegistryObject<EntityType<DigimonEntity>> SABERDRAMON = DIGIMONS.register("saberdramon",
            () -> EntityType.Builder.<DigimonEntity>of((type, world) -> new FlyingDigimonEntity(type, world)
                                    .setMountDigimon(-0.6)
                                    .setBabyDrops(BabyDigimonItems.NYOKIMON)
                                    .setAnimations("idle7", "sit6", "walk9", null, "attack6", "shoot5")
                            , MobCategory.CREATURE)
                    .sized(1.0f, 2.50f)
                    .build(new ResourceLocation(TheDigiMod.MOD_ID, "saberdramon").toString()));

    public static final RegistryObject<EntityType<DigimonEntity>> MAILBIRDRAMON = DIGIMONS.register("mailbirdramon",
            () -> EntityType.Builder.<DigimonEntity>of((type, world) -> new FlyingDigimonEntity(type, world)
                                    .setMountDigimon(-0.6)
                                    .setBabyDrops(BabyDigimonItems.NYOKIMON)
                                    .setAnimations("idle8", "sit5", "walk13", null, "attack6", "shoot8")
                            , MobCategory.CREATURE)
                    .sized(1.0f, 2.50f)
                    .build(new ResourceLocation(TheDigiMod.MOD_ID, "mailbirdramon").toString()));

    public static final RegistryObject<EntityType<DigimonEntity>> AKATORIMON = DIGIMONS.register("akatorimon",
            () -> EntityType.Builder.<DigimonEntity>of((type, world) -> new DigimonEntity(type, world)
                                    .setBabyDrops(BabyDigimonItems.NYOKIMON)
                                    .setAnimations("idle8", "sit6", "walk7", null, "attack5", null)
                            , MobCategory.CREATURE)
                    .sized(1.0f, 2.5f)
                    .build(new ResourceLocation(TheDigiMod.MOD_ID, "akatorimon").toString()));


    public static final RegistryObject<EntityType<DigimonEntity>> LOPMON = DIGIMONS.register("lopmon",
            () -> EntityType.Builder.<DigimonEntity>of((type, world) -> new DigimonEntity(type, world)
                                    .setBabyDrops(BabyDigimonItems.CONOMON)
                                    .setAnimations("idle3", "sit8", "walk7", null, "attack8", "shoot5")
                            , MobCategory.CREATURE)
                    .sized(0.75f, 1.5f)
                    .build(new ResourceLocation(TheDigiMod.MOD_ID, "lopmon").toString()));

    public static final RegistryObject<EntityType<DigimonEntity>> BLACKGALGOMON = DIGIMONS.register("blackgalgomon",
            () -> EntityType.Builder.<DigimonEntity>of((type, world) -> new DigimonEntity(type, world)
                                    .setBabyDrops(BabyDigimonItems.CONOMON)
                                    .setAnimations("idle10", "sit16", "walk12", null, "attack13", "shoot8")
                            , MobCategory.CREATURE)
                    .sized(1.0f, 2.50f)
                    .build(new ResourceLocation(TheDigiMod.MOD_ID, "blackgalgomon").toString()));

    public static final RegistryObject<EntityType<DigimonEntity>> TURUIEMON = DIGIMONS.register("turuiemon",
            () -> EntityType.Builder.<DigimonEntity>of((type, world) -> new DigimonEntity(type, world)
                                    .setBabyDrops(BabyDigimonItems.CONOMON)
                                    .setAnimations("idle6", "sit6", "walk7", null, null, "attack")
                            , MobCategory.CREATURE)
                    .sized(1.0f, 2f)
                    .build(new ResourceLocation(TheDigiMod.MOD_ID, "turuiemon").toString()));

    public static final RegistryObject<EntityType<DigimonEntity>> WENDIMON = DIGIMONS.register("wendimon",
            () -> EntityType.Builder.<DigimonEntity>of((type, world) -> new DigimonEntity(type, world)
                                    .setMountDigimon(0.2)
                                    .setBabyDrops(BabyDigimonItems.CONOMON)
                                    .setAnimations("idle3", "sit5", "walk9", null, "attack6", null)
                            , MobCategory.CREATURE)
                    .sized(1.50f, 2.5f)
                    .build(new ResourceLocation(TheDigiMod.MOD_ID, "wendimon").toString()));


    public static final RegistryObject<EntityType<DigimonEntity>> IMPMON = DIGIMONS.register("impmon",
            () -> EntityType.Builder.<DigimonEntity>of((type, world) -> new DigimonEntity(type, world)
                                    .setBabyDrops(BabyDigimonItems.KIIMON)
                                    .setAnimations("idle3", "sit3", "walk5", null, "attack7", "shoot2")
                            , MobCategory.CREATURE)
                    .sized(0.75f, 1.5f)
                    .build(new ResourceLocation(TheDigiMod.MOD_ID, "impmon").toString()));

    public static final RegistryObject<EntityType<DigimonEntity>> BAKEMON = DIGIMONS.register("bakemon",
            () -> EntityType.Builder.<DigimonEntity>of((type, world) -> new DigimonEntity(type, world)
                                    .setBabyDrops(BabyDigimonItems.KIIMON)
                                    .setAnimations("idle8", "sit7", "fly4", "fly4", "attack7", null)
                            , MobCategory.CREATURE)
                    .sized(1f, 1.75f)
                    .build(new ResourceLocation(TheDigiMod.MOD_ID, "bakemon").toString()));

    public static final RegistryObject<EntityType<DigimonEntity>> ICEDEVIMON = DIGIMONS.register("icedevimon",
            () -> EntityType.Builder.<DigimonEntity>of((type, world) -> new DigimonEntity(type, world)
                                    .setBabyDrops(BabyDigimonItems.KIIMON)
                                    .setAnimations("idle3", "sit6", "walk7", "fly4", "attack5", "shoot6")
                            , MobCategory.CREATURE)
                    .sized(1f, 2.75f)
                    .build(new ResourceLocation(TheDigiMod.MOD_ID, "icedevimon").toString()));

    public static final RegistryObject<EntityType<DigimonEntity>> BOOGIEMON = DIGIMONS.register("boogiemon",
            () -> EntityType.Builder.<DigimonEntity>of((type, world) -> new FlyingDigimonEntity(type, world)
                                    .setBabyDrops(BabyDigimonItems.KIIMON)
                                    .setAnimations("idle3", "sit6", "walk7", "fly4", "attack5", "shoot6")
                            , MobCategory.CREATURE)
                    .sized(1f, 2.50f)
                    .build(new ResourceLocation(TheDigiMod.MOD_ID, "boogiemon").toString()));

    public static final RegistryObject<EntityType<DigimonEntity>> WIZARDMON = DIGIMONS.register("wizardmon",
            () -> EntityType.Builder.<DigimonEntity>of((type, world) -> new DigimonEntity(type, world)
                                    .setBabyDrops(BabyDigimonItems.KIIMON)
                                    .setAnimations("idle4", "sit6", "walk6", null, "attack5", "shoot2")
                            , MobCategory.CREATURE)
                    .sized(1f, 2.50f)
                    .build(new ResourceLocation(TheDigiMod.MOD_ID, "wizardmon").toString()));


    public static final RegistryObject<EntityType<DigimonEntity>> SUNARIZAMON = DIGIMONS.register("sunarizamon",
            () -> EntityType.Builder.<DigimonEntity>of((type, world) -> new DigimonEntity(type, world)
                                    .setBabyDrops(BabyDigimonItems.SUNAMON)
                                    .setAnimations("idle3", "sit12", "walk7", null, "attack3", "shoot6")
                            , MobCategory.CREATURE)
                    .sized(1.50f, 0.75f)
                    .build(new ResourceLocation(TheDigiMod.MOD_ID, "sunarizamon").toString()));

    public static final RegistryObject<EntityType<DigimonEntity>> GOLEMON = DIGIMONS.register("golemon",
            () -> EntityType.Builder.<DigimonEntity>of((type, world) -> new DigimonEntity(type, world)
                                    .setMountDigimon(0d)
                                    .setBabyDrops(BabyDigimonItems.SUNAMON)
                                    .setAnimations("idle5", "sit3", null, null, "attack6", null)
                            , MobCategory.CREATURE)
                    .sized(1.50f, 2.50f)
                    .build(new ResourceLocation(TheDigiMod.MOD_ID, "golemon").toString()));

    public static final RegistryObject<EntityType<DigimonEntity>> BABOONGAMON = DIGIMONS.register("baboongamon",
            () -> EntityType.Builder.<DigimonEntity>of((type, world) -> new DigimonEntity(type, world)
                                    .setMountDigimon(0.1d)
                                    .setBabyDrops(BabyDigimonItems.SUNAMON)
                                    .setAnimations("idle8", "sit5", "walk9", null, "attack7", null)
                            , MobCategory.CREATURE)
                    .sized(1.50f, 2.50f)
                    .build(new ResourceLocation(TheDigiMod.MOD_ID, "baboongamon").toString()));

    public static final RegistryObject<EntityType<DigimonEntity>> CYCLOMON = DIGIMONS.register("cyclomon",
            () -> EntityType.Builder.<DigimonEntity>of((type, world) -> new DigimonEntity(type, world)
                                    .setMountDigimon(0)
                                    .setBabyDrops(BabyDigimonItems.SUNAMON, BabyDigimonItems.PUNIMON)
                                    .setAnimations("idle5", "sit5", "walk7", null, null, null)
                            , MobCategory.CREATURE)
                    .sized(1.50f, 2.50f)
                    .build(new ResourceLocation(TheDigiMod.MOD_ID, "cyclomon").toString()));

    public static final RegistryObject<EntityType<DigimonEntity>> TORTAMON = DIGIMONS.register("tortamon",
            () -> EntityType.Builder.<DigimonEntity>of((type, world) -> new DigimonEntity(type, world)
                                    .setBabyDrops(BabyDigimonItems.SUNAMON, BabyDigimonItems.DATIRIMON)
                                    .setAnimations("idle5", "sit6", "walk7", null, "attack3", "shoot6")
                            , MobCategory.CREATURE)
                    .sized(1.50f, 2.50f)
                    .build(new ResourceLocation(TheDigiMod.MOD_ID, "tortamon").toString()));

    public static final RegistryObject<EntityType<DigimonEntity>> PATAMON = DIGIMONS.register("patamon",
            () -> EntityType.Builder.<DigimonEntity>of((type, world) -> new FlyingDigimonEntity(type, world)
                                    .setBabyDrops(BabyDigimonItems.POYOMON)
                                    .setAnimations("idle5", "sit2", null, "fly4", "attack10", "attack10")
                            , MobCategory.CREATURE)
                    .sized(1.50f, 1.50f)
                    .build(new ResourceLocation(TheDigiMod.MOD_ID, "patamon").toString()));

    public static final RegistryObject<EntityType<DigimonEntity>> UNIMON = DIGIMONS.register("unimon",
            () -> EntityType.Builder.<DigimonEntity>of((type, world) -> new FlyingDigimonEntity(type, world)
                                    .setMountDigimon(0)
                                    .setBabyDrops(BabyDigimonItems.POYOMON)
                                    .setAnimations("idle3", "sit11", "walk7", "fly4", "attack3", "shoot6")
                            , MobCategory.CREATURE)
                    .sized(1.5f, 2f)
                    .build(new ResourceLocation(TheDigiMod.MOD_ID, "unimon").toString()));

    public static final RegistryObject<EntityType<DigimonEntity>> PEGASMON = DIGIMONS.register("pegasmon",
            () -> EntityType.Builder.<DigimonEntity>of((type, world) -> new FlyingDigimonEntity(type, world)
                                    .setMountDigimon(-0.15)
                                    .setBabyDrops(BabyDigimonItems.POYOMON)
                                    .setAnimations("idle3", "sit11", "walk7", "fly4", "attack3", "shoot6")
                            , MobCategory.CREATURE)
                    .sized(1.5f, 2f)
                    .build(new ResourceLocation(TheDigiMod.MOD_ID, "pegasmon").toString()));

    public static final RegistryObject<EntityType<DigimonEntity>> MIMICMON = DIGIMONS.register("mimicmon",
            () -> EntityType.Builder.<DigimonEntity>of((type, world) -> new DigimonEntity(type, world)
                                    .setBabyDrops(BabyDigimonItems.POYOMON)
                                    .setAnimations("idle8", "sit5", "walk9", null, null, null)
                            , MobCategory.CREATURE)
                    .sized(1.5f, 2f)
                    .build(new ResourceLocation(TheDigiMod.MOD_ID, "mimicmon").toString()));

    public static final RegistryObject<EntityType<DigimonEntity>> CENTALMON = DIGIMONS.register("centalmon",
            () -> EntityType.Builder.<DigimonEntity>of((type, world) -> new DigimonEntity(type, world)
                                    .setMountDigimon(-0.3)
                                    .setBabyDrops(BabyDigimonItems.POYOMON)
                                    .setAnimations("idle3", "sit11", "walk7", null, "attack3", "shoot6")
                            , MobCategory.CREATURE)
                    .sized(1.5f, 2f)
                    .build(new ResourceLocation(TheDigiMod.MOD_ID, "centalmon").toString()));

    public static final RegistryObject<EntityType<DigimonEntity>> ANGEMON = DIGIMONS.register("angemon",
            () -> EntityType.Builder.<DigimonEntity>of((type, world) -> new FlyingDigimonEntity(type, world)
                                    .setBabyDrops(BabyDigimonItems.POYOMON)
                                    .setAnimations("idle8", "sit9", "walk7", "float", "attack8", "attack8")
                            , MobCategory.CREATURE)
                    .sized(1.50f, 2f)
                    .build(new ResourceLocation(TheDigiMod.MOD_ID, "angemon").toString()));

    public static final RegistryObject<EntityType<DigimonEntity>> SHOUTMON = DIGIMONS.register("shoutmon",
            () -> EntityType.Builder.<DigimonEntity>of((type, world) -> new DigimonEntity(type, world)
                                    .setBabyDrops(BabyDigimonItems.JYARIMON)
                                    .setAnimations("idle3", null, "walk12", null, "attack7", "shoot7")
                            , MobCategory.CREATURE)
                    .sized(1f, 1.75f)
                    .build(new ResourceLocation(TheDigiMod.MOD_ID, "shoutmon").toString()));

    public static final RegistryObject<EntityType<DigimonEntity>> BALLISTAMON = DIGIMONS.register("ballistamon",
            () -> EntityType.Builder.<DigimonEntity>of((type, world) -> new DigimonEntity(type, world)
                                    .setBabyDrops(BabyDigimonItems.BUBBMON)
                                    .setAnimations("idle3", "sit6", "walk12", null, "attack12", null)
                            , MobCategory.CREATURE)
                    .sized(1.5f, 2f)
                    .build(new ResourceLocation(TheDigiMod.MOD_ID, "ballistamon").toString()));

    public static final RegistryObject<EntityType<DigimonEntity>> REDVEEDRAMON = DIGIMONS.register("redveedramon",
            () -> EntityType.Builder.<DigimonEntity>of((type, world) -> new DigimonEntity(type, world)
                                    .setBabyDrops(BabyDigimonItems.JYARIMON)
                                    .setAnimations("idle3", null, "walk7", null, null, "attack6")
                            , MobCategory.CREATURE)
                    .sized(1.0f, 2.50f)
                    .build(new ResourceLocation(TheDigiMod.MOD_ID, "redveedramon").toString()));

    public static final RegistryObject<EntityType<DigimonEntity>> SHOUTMONX2 = DIGIMONS.register("shoutmonx2",
            () -> EntityType.Builder.<DigimonEntity>of((type, world) -> new DigimonEntity(type, world)
                                    .setBabyDrops(BabyDigimonItems.BUBBMON, BabyDigimonItems.JYARIMON)
                                    .setAnimations("idle3", "sit6", "walk12", null, "attack12", null)
                            , MobCategory.CREATURE)
                    .sized(1.5f, 2f)
                    .build(new ResourceLocation(TheDigiMod.MOD_ID, "shoutmonx2").toString()));

    public static final RegistryObject<EntityType<DigimonEntity>> KINGSHOUTMON = DIGIMONS.register("kingshoutmon",
            () -> EntityType.Builder.<DigimonEntity>of((type, world) -> new DigimonEntity(type, world)
                                    .setBabyDrops(BabyDigimonItems.JYARIMON)
                                    .setAnimations("idle8", "sit6", "walk7", null, "attack5", "attack12")
                            , MobCategory.CREATURE)
                    .sized(1.5f, 2f)
                    .build(new ResourceLocation(TheDigiMod.MOD_ID, "kingshoutmon").toString()));

    public static final RegistryObject<EntityType<DigimonEntity>> SHOUTMONX3 = DIGIMONS.register("shoutmonx3",
            () -> EntityType.Builder.<DigimonEntity>of((type, world) -> new DigimonEntity(type, world)
                                    .setBabyDrops(BabyDigimonItems.BUBBMON, BabyDigimonItems.JYARIMON, BabyDigimonItems.PUNIMON)
                                    .setAnimations("idle5", "sit14", "walk5", null, "attack12", "attack6")
                            , MobCategory.CREATURE)
                    .sized(1.5f, 3.5f)
                    .build(new ResourceLocation(TheDigiMod.MOD_ID, "shoutmonx3").toString()));

    public static final RegistryObject<EntityType<DigimonEntity>> OMEGASHOUTMON = DIGIMONS.register("omegashoutmon",
            () -> EntityType.Builder.<DigimonEntity>of((type, world) -> new DigimonEntity(type, world)
                                    .setBabyDrops(BabyDigimonItems.JYARIMON)
                                    .setAnimations("idle8", "sit15", "walk12", null, "attack13", null)
                            , MobCategory.CREATURE)
                    .sized(1.5f, 3f)
                    .build(new ResourceLocation(TheDigiMod.MOD_ID, "omegashoutmon").toString()));



    public static final RegistryObject<EntityType<DigimonEntity>> MAMEMON = DIGIMONS.register("mamemon",
            () -> EntityType.Builder.<DigimonEntity>of((type, world) -> new DigimonEntity(type, world)
                                    .setBabyDrops(BabyDigimonItems.DOKIMON)
                                    .setAnimations("idle3", "sit4", "walk7",null,null,"attack")
                            , MobCategory.CREATURE)
                    .sized(0.8f,0.95f)
                    .build(new ResourceLocation(TheDigiMod.MOD_ID, "mamemon").toString()));

    public static final RegistryObject<EntityType<DigimonEntity>> MAMETYRAMON = DIGIMONS.register("mametyramon",
            () -> EntityType.Builder.<DigimonEntity>of((type, world) -> new DigimonEntity(type, world)
                                    .setBabyDrops(BabyDigimonItems.BOTAMON, BabyDigimonItems.DOKIMON)
                                    .setAnimations("idle9", "sit3", "walk7",null,"attack12","shoot8")
                            , MobCategory.CREATURE)
                    .sized(0.8f,0.95f)
                    .build(new ResourceLocation(TheDigiMod.MOD_ID, "mametyramon").toString()));

    public static final RegistryObject<EntityType<DigimonEntity>> AEROVEEDRAMON = DIGIMONS.register("aeroveedramon",
            () -> EntityType.Builder.<DigimonEntity>of((type, world) -> new FlyingDigimonEntity(type, world)
                                    .setMountDigimon(0.25)
                                    .setBabyDrops(BabyDigimonItems.BOTAMON)
                                    .setAnimations("idle5","sit6","walk9","float","attack7","attack6")
                            , MobCategory.CREATURE)
                    .sized(1.3f,2.7f)
                    .build(new ResourceLocation(TheDigiMod.MOD_ID, "aeroveedramon").toString()));

    public static final RegistryObject<EntityType<DigimonEntity>> WEREGARURUMON = DIGIMONS.register("weregarurumon",
            () -> EntityType.Builder.<DigimonEntity>of((type, world) -> new DigimonEntity(type, world)
                                    .setBabyDrops(BabyDigimonItems.PUNIMON)
                                    .setAnimations("idle3","sit13","walk10",null,null,null)
                                    .setDigitronEvo("blackweregarurumon")
                            , MobCategory.CREATURE)
                    .sized(1.50f,2.4f)
                    .build(new ResourceLocation(TheDigiMod.MOD_ID, "weregarurumon").toString()));

    public static final RegistryObject<EntityType<DigimonEntity>> BLACKWEREGARURUMON = DIGIMONS.register("blackweregarurumon",
            () -> EntityType.Builder.<DigimonEntity>of((type, world) -> new DigimonEntity(type, world)
                                    .setBabyDrops(BabyDigimonItems.PUNIMON)
                                    .setAnimations("idle3","sit13","walk10",null,null,null)
                            , MobCategory.CREATURE)
                    .sized(1.50f,2.4f)
                    .build(new ResourceLocation(TheDigiMod.MOD_ID, "blackweregarurumon").toString()));

    public static final RegistryObject<EntityType<DigimonEntity>> METALGREYMON = DIGIMONS.register("metalgreymon",
            () -> EntityType.Builder.<DigimonEntity>of((type, world) -> new FlyingDigimonEntity(type, world)
                                    .setMountDigimon(0.35)
                                    .setBabyDrops(BabyDigimonItems.BOTAMON)
                                    .setDigitronEvo("metalgreymonvirus")
                                    .setAnimations("idle9","sit6","walk9","float2","attack11",null)
                            , MobCategory.CREATURE)
                    .sized(1.5f,2.9f)
                    .build(new ResourceLocation(TheDigiMod.MOD_ID, "metalgreymon").toString()));

    public static final RegistryObject<EntityType<DigimonEntity>> MEGADRAMON = DIGIMONS.register("megadramon",
            () -> EntityType.Builder.<DigimonEntity>of((type, world) -> new FlyingDigimonEntity(type, world)
                                    .setMountDigimon(0.35)
                                    .setBabyDrops(BabyDigimonItems.PETITMON, BabyDigimonItems.JYARIMON)
                                    .setDigitronEvo("gigadramon")
                                    .setAnimations("idle8","sit6","float2","float2","attack12","shoot8")
                            , MobCategory.CREATURE)
                    .sized(1.5f,2.9f)
                    .build(new ResourceLocation(TheDigiMod.MOD_ID, "megadramon").toString()));

    public static final RegistryObject<EntityType<DigimonEntity>> GIGADRAMON = DIGIMONS.register("gigadramon",
            () -> EntityType.Builder.<DigimonEntity>of((type, world) -> new FlyingDigimonEntity(type, world)
                                    .setMountDigimon(0.35)
                                    .setBabyDrops(BabyDigimonItems.PETITMON, BabyDigimonItems.BOTAMON)
                                    .setAnimations("idle8",null,"float2","float2","attack12","shoot8")
                            , MobCategory.CREATURE)
                    .sized(1.5f,2.9f)
                    .build(new ResourceLocation(TheDigiMod.MOD_ID, "gigadramon").toString()));

    public static final RegistryObject<EntityType<DigimonEntity>> MEGALOGROWLMON = DIGIMONS.register("megalogrowlmon",
            () -> EntityType.Builder.<DigimonEntity>of((type, world) -> new DigimonEntity(type, world)
                                    .setMountDigimon(-0.2)
                                    .setBabyDrops(BabyDigimonItems.JYARIMON)
                                    .setDigitronEvo("blackmegalogrowlmon")
                                    .setAnimations("idle9",null,"walk9",null,"attack7","shoot5")
                            , MobCategory.CREATURE)
                    .sized(1.5f,2.9f)
                    .build(new ResourceLocation(TheDigiMod.MOD_ID, "megalogrowlmon").toString()));

    public static final RegistryObject<EntityType<DigimonEntity>> MEGALOGROWLMONDATA = DIGIMONS.register("megalogrowlmondata",
            () -> EntityType.Builder.<DigimonEntity>of((type, world) -> new DigimonEntity(type, world)
                                    .setMountDigimon(-0.2)
                                    .setBabyDrops(BabyDigimonItems.JYARIMON, BabyDigimonItems.PETITMON, BabyDigimonItems.SUNAMON)
                                    .setAnimations("idle9","sit6","walk9",null,"attack7","shoot5")
                            , MobCategory.CREATURE)
                    .sized(1.5f,2.9f)
                    .build(new ResourceLocation(TheDigiMod.MOD_ID, "megalogrowlmondata").toString()));

    public static final RegistryObject<EntityType<DigimonEntity>> BLACKMEGALOGROWLMON = DIGIMONS.register("blackmegalogrowlmon",
            () -> EntityType.Builder.<DigimonEntity>of((type, world) -> new DigimonEntity(type, world)
                                    .setMountDigimon(-0.2)
                                    .setBabyDrops(BabyDigimonItems.JYARIMON, BabyDigimonItems.BOTAMON)
                                    .setAnimations("idle9","sit6","walk9",null,"attack7","shoot5")
                            , MobCategory.CREATURE)
                    .sized(1.5f,2.9f)
                    .build(new ResourceLocation(TheDigiMod.MOD_ID, "blackmegalogrowlmon").toString()));

    public static final RegistryObject<EntityType<DigimonEntity>> METALTYRANNOMON = DIGIMONS.register("metaltyrannomon",
            () -> EntityType.Builder.<DigimonEntity>of((type, world) -> new DigimonEntity(type, world)
                                    .setMountDigimon(0.1)
                                    .setBabyDrops(BabyDigimonItems.BOTAMON)
                                    .setAnimations("idle5","sit6","walk9",null,"attack6",null)
                            , MobCategory.CREATURE)
                    .sized(1.5f,2.9f)
                    .build(new ResourceLocation(TheDigiMod.MOD_ID, "metaltyrannomon").toString()));

    public static final RegistryObject<EntityType<DigimonEntity>> THETISMON = DIGIMONS.register("thetismon",
            () -> EntityType.Builder.<DigimonEntity>of((type, world) -> new DigimonEntity(type, world)
                                    .setBabyDrops(BabyDigimonItems.PUYOMON)
                                    .setAnimations("idle3","sit6","walk10","fly6",null,"shoot7")
                            , MobCategory.CREATURE)
                    .sized(1.50f,2.8f)
                    .build(new ResourceLocation(TheDigiMod.MOD_ID, "thetismon").toString()));

    public static final RegistryObject<EntityType<DigimonEntity>> METALGREYMONVIRUS = DIGIMONS.register("metalgreymonvirus",
            () -> EntityType.Builder.<DigimonEntity>of((type, world) -> new FlyingDigimonEntity(type, world)
                                    .setMountDigimon(0.35)
                                    .setBabyDrops(BabyDigimonItems.BOTAMON)
                                    .setAnimations("idle9","sit6","walk9","float2","attack11",null)
                            , MobCategory.CREATURE)
                    .sized(1.5f,2.9f)
                    .build(new ResourceLocation(TheDigiMod.MOD_ID, "metalgreymonvirus").toString()));

    public static final RegistryObject<EntityType<DigimonEntity>> GROUNDRAMON = DIGIMONS.register("groundramon",
            () -> EntityType.Builder.<DigimonEntity>of((type, world) -> new DigimonEntity(type, world)
                                    .setMountDigimon(0)
                                    .setBabyDrops(BabyDigimonItems.BOTAMON, BabyDigimonItems.PETITMON)
                                    .setAnimations("idle5","sit5","walk7",null,"attack4","shoot3")
                            , MobCategory.CREATURE)
                    .sized(1.7f,1.9f)
                    .build(new ResourceLocation(TheDigiMod.MOD_ID, "groundramon").toString()));

    public static final RegistryObject<EntityType<DigimonEntity>> BRACHIMON = DIGIMONS.register("brachimon",
            () -> EntityType.Builder.<DigimonEntity>of((type, world) -> new DigimonEntity(type, world)
                                    .setMountDigimon(0)
                                    .setBabyDrops(BabyDigimonItems.BOTAMON, BabyDigimonItems.SUNAMON, BabyDigimonItems.DATIRIMON)
                                    .setAnimations("idle5","sit5",null,null,"attack4","shoot2")
                            , MobCategory.CREATURE)
                    .sized(1.5f,3.9f)
                    .build(new ResourceLocation(TheDigiMod.MOD_ID, "brachimon").toString()));

    public static final RegistryObject<EntityType<DigimonEntity>> GOGMAMON = DIGIMONS.register("gogmamon",
            () -> EntityType.Builder.<DigimonEntity>of((type, world) -> new DigimonEntity(type, world)
                                    .setMountDigimon(0.1)
                                    .setBabyDrops(BabyDigimonItems.SUNAMON)
                                    .setAnimations("idle8","sit5","walk9",null,"attack8","attack11")
                            , MobCategory.CREATURE)
                    .sized(1.5f,2.9f)
                    .build(new ResourceLocation(TheDigiMod.MOD_ID, "gogmamon").toString()));

    public static final RegistryObject<EntityType<DigimonEntity>> ALTURKABUTERIMONBLUE = DIGIMONS.register("alturkabuterimonblue",
            () -> EntityType.Builder.<DigimonEntity>of((type, world) -> new DigimonEntity(type, world)
                                    .setBabyDrops(BabyDigimonItems.BUBBMON)
                                    .setAnimations("idle9","sit5","walk9",null,"attack7","shoot5")
                            , MobCategory.CREATURE)
                    .sized(1.5f,2.9f)
                    .build(new ResourceLocation(TheDigiMod.MOD_ID, "alturkabuterimonblue").toString()));

    public static final RegistryObject<EntityType<DigimonEntity>> ALTURKABUTERIMON = DIGIMONS.register("alturkabuterimon",
            () -> EntityType.Builder.<DigimonEntity>of((type, world) -> new DigimonEntity(type, world)
                                    .setBabyDrops(BabyDigimonItems.BUBBMON)
                                    .setAnimations("idle9","sit5","walk9",null,"attack7","shoot5")
                            , MobCategory.CREATURE)
                    .sized(1.5f,2.9f)
                    .build(new ResourceLocation(TheDigiMod.MOD_ID, "alturkabuterimon").toString()));

    public static final RegistryObject<EntityType<DigimonEntity>> MONZAEMON = DIGIMONS.register("monzaemon",
            () -> EntityType.Builder.<DigimonEntity>of((type, world) -> new DigimonEntity(type, world)
                                    .setBabyDrops(
                                            BabyDigimonItems.BOTAMON, BabyDigimonItems.BUBBMON, BabyDigimonItems.POYOMON, BabyDigimonItems.SUNAMON,
                                            BabyDigimonItems.CONOMON, BabyDigimonItems.JYARIMON, BabyDigimonItems.PUNIMON, BabyDigimonItems.PUYOMON,
                                            BabyDigimonItems.PETITMON, BabyDigimonItems.DATIRIMON, BabyDigimonItems.NYOKIMON, BabyDigimonItems.KIIMON,
                                            BabyDigimonItems.DOKIMON)
                                    .setAnimations("idle3","sit6","walk7",null,null,"attack5")
                            , MobCategory.CREATURE)
                    .sized(1.5f,2.9f)
                    .build(new ResourceLocation(TheDigiMod.MOD_ID, "monzaemon").toString()));

    public static final RegistryObject<EntityType<DigimonEntity>> BLACKMACHGAOGAMON = DIGIMONS.register("blackmachgaogamon",
            () -> EntityType.Builder.<DigimonEntity>of((type, world) -> new DigimonEntity(type, world)
                                    .setBabyDrops(BabyDigimonItems.PUNIMON)
                                    .setAnimations("idle3","sit13","walk10",null,null,"shoot5")
                            , MobCategory.CREATURE)
                    .sized(1.50f,2.9f)
                    .build(new ResourceLocation(TheDigiMod.MOD_ID, "blackmachgaogamon").toString()));

    public static final RegistryObject<EntityType<DigimonEntity>> GARUDAMON = DIGIMONS.register("garudamon",
            () -> EntityType.Builder.<DigimonEntity>of((type, world) -> new FlyingDigimonEntity(type, world)
                                    .setMountDigimon(1)
                                    .setBabyDrops(BabyDigimonItems.NYOKIMON)
                                    .setAnimations("idle3","sit13","walk9","float2","attack6","shoot7")
                            , MobCategory.CREATURE)
                    .sized(1.9f,3.9f)
                    .build(new ResourceLocation(TheDigiMod.MOD_ID, "garudamon").toString()));

    public static final RegistryObject<EntityType<DigimonEntity>> OKUWAMON = DIGIMONS.register("okuwamon",
            () -> EntityType.Builder.<DigimonEntity>of((type, world) -> new FlyingDigimonEntity(type, world)
                                    .setMountDigimon(0.2)
                                    .setBabyDrops(BabyDigimonItems.BUBBMON, BabyDigimonItems.DOKIMON)
                                    .setAnimations("idle8","sit5","walk7","fly7","attack7","attack6")
                            , MobCategory.CREATURE)
                    .sized(1.5f,2.9f)
                    .build(new ResourceLocation(TheDigiMod.MOD_ID, "okuwamon").toString()));

    public static final RegistryObject<EntityType<DigimonEntity>> SHAWUJINMON = DIGIMONS.register("shawujinmon",
            () -> EntityType.Builder.<DigimonEntity>of((type, world) -> new DigimonEntity(type, world)
                                    .setBabyDrops(BabyDigimonItems.DATIRIMON)
                                    .setAnimations("idle4","sit14","walk6",null,"attack5","shoot5")
                            , MobCategory.CREATURE)
                    .sized(1.25f,3.5f)
                    .build(new ResourceLocation(TheDigiMod.MOD_ID, "shawujinmon").toString()));

    public static final RegistryObject<EntityType<DigimonEntity>> ANDIRAMON = DIGIMONS.register("andiramon",
            () -> EntityType.Builder.<DigimonEntity>of((type, world) -> new DigimonEntity(type, world)
                                    .setBabyDrops(BabyDigimonItems.CONOMON)
                                    .setAnimations("idle8","sit13","walk10",null,"attack7",null)
                            , MobCategory.CREATURE)
                    .sized(1.25f,2.9f)
                    .build(new ResourceLocation(TheDigiMod.MOD_ID, "andiramon").toString()));

    public static final RegistryObject<EntityType<DigimonEntity>> HOLYANGEMON = DIGIMONS.register("holyangemon",
            () -> EntityType.Builder.<DigimonEntity>of((type, world) -> new FlyingDigimonEntity(type, world)
                                    .setBabyDrops(BabyDigimonItems.POYOMON)
                                    .setAnimations("idle8","sit9","walk6","fly6","attack11","shoot5")
                            , MobCategory.CREATURE)
                    .sized(1.25f,3.3f)
                    .build(new ResourceLocation(TheDigiMod.MOD_ID, "holyangemon").toString()));

    public static final RegistryObject<EntityType<DigimonEntity>> MARINEDEVIM0N = DIGIMONS.register("marinedevimon",
            () -> EntityType.Builder.<DigimonEntity>of((type, world) -> new DigimonEntity(type, world).setBabyDrops(BabyDigimonItems.PUYOMON, BabyDigimonItems.KIIMON)
                                    .setAnimations(null,"sit9","walk9",null,"attack6","shoot")
                            , MobCategory.CREATURE)
                    .sized(1.25f,3.5f)
                    .build(new ResourceLocation(TheDigiMod.MOD_ID, "marinedevimon").toString()));

    public static final RegistryObject<EntityType<DigimonEntity>> PAILDRAMON = DIGIMONS.register("paildramon",
            () -> EntityType.Builder.<DigimonEntity>of((type, world) -> new DigimonEntity(type, world).setBabyDrops(BabyDigimonItems.CHICOMON)
                                    .setAnimations("idle3", "sit13", "walk10", null, "attack13", "shoot3")
                            , MobCategory.CREATURE)
                    .sized(1.0f, 3f)
                    .build(new ResourceLocation(TheDigiMod.MOD_ID, "paildramon").toString()));

    public static final RegistryObject<EntityType<DigimonEntity>> CYBERDRAMON = DIGIMONS.register("cyberdramon",
            () -> EntityType.Builder.<DigimonEntity>of((type, world) -> new DigimonEntity(type, world).setBabyDrops(BabyDigimonItems.CHICOMON, BabyDigimonItems.JYARIMON)
                                    .setAnimations("idle8", "sit9", "walk5", null, "attack12", "shoot8")
                            , MobCategory.CREATURE)
                    .sized(1.0f, 3f)
                    .build(new ResourceLocation(TheDigiMod.MOD_ID, "cyberdramon").toString()));

    public static final RegistryObject<EntityType<DigimonEntity>> GOLDVEEDRAMON = DIGIMONS.register("goldveedramon",
            () -> EntityType.Builder.<DigimonEntity>of((type, world) -> new DigimonEntity(type, world)
                                    .setBabyDrops(BabyDigimonItems.BOTAMON, BabyDigimonItems.CHICOMON)
                                    .setAnimations("idle3", null, "walk7", null, null, "attack6")
                            , MobCategory.CREATURE)
                    .sized(1.25f, 2.75f)
                    .build(new ResourceLocation(TheDigiMod.MOD_ID, "goldveedramon").toString()));

    public static final RegistryObject<EntityType<DigimonEntity>> MANTICOREMON = DIGIMONS.register("manticoremon",
            () -> EntityType.Builder.<DigimonEntity>of((type, world) -> new DigimonEntity(type, world)
                                    .setMountDigimon(-0.2f)
                                    .setBabyDrops(BabyDigimonItems.POYOMON, BabyDigimonItems.CHICOMON)
                                    .setAnimations("idle8", "sit6", "walk9", null, "attack7", "shoot8")
                            , MobCategory.CREATURE)
                    .sized(1.25f, 2.75f)
                    .build(new ResourceLocation(TheDigiMod.MOD_ID, "manticoremon").toString()));

    public static final RegistryObject<EntityType<DigimonEntity>> SAGGITARIMON = DIGIMONS.register("saggitarimon",
            () -> EntityType.Builder.<DigimonEntity>of((type, world) -> new DigimonEntity(type, world)
                                    .setMountDigimon(-0.2f)
                                    .setBabyDrops(BabyDigimonItems.CHICOMON)
                                    .setAnimations("idle9", "sit5", "walk7", null, "attack3", "shoot10")
                            , MobCategory.CREATURE)
                    .sized(1.25f, 3.5f)
                    .build(new ResourceLocation(TheDigiMod.MOD_ID, "saggitarimon").toString()));
}
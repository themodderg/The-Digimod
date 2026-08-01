package net.modderg.thedigimod.server.entity.managers;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.CommonColors;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.common.capabilities.ForgeCapabilities;
import net.modderg.thedigimod.TheDigiMod;
import net.modderg.thedigimod.server.entity.DigimonEntity;
import net.modderg.thedigimod.client.gui.DigiviceScreenStats;

import java.util.LinkedList;
import java.util.concurrent.atomic.AtomicBoolean;

public class EvolutionCondition {

    protected DigimonEntity digimon = null;
    private boolean alwaysTrue = false;

    private String evolution;

    private String rank = "zero";

    /**
     * Registry name of an item that actively triggers this evolution (e.g.
     * "thedigimod:black_digitron"), or null for a normal, passive evolution.
     *
     * <p>An evolution with a trigger item is NEVER picked by
     * {@link DigimonEntity#getNextPossibleEvoCond()} (the passive level-up
     * path), no matter what {@link #meetsConditions()} says — it only
     * happens through an explicit item click (see
     * {@link net.modderg.thedigimod.server.item.custom.EvolutionTriggerItem}).
     * Regular {@link #conditions} still apply on top of that: they can gate
     * whether the item is allowed to work yet (e.g. require a minimum win
     * count before the corrupted form is accessible), they just never make
     * it happen on their own.</p>
     */
    private String triggerItem;

    public EvolutionCondition setTriggerItem(String itemId){
        this.triggerItem = itemId;
        return this;
    }

    public String getTriggerItem(){
        return triggerItem;
    }

    /** @return true if this evolution only happens via an item click, never automatically on level-up. */
    public boolean requiresActiveTrigger(){
        return triggerItem != null;
    }

    public EvolutionCondition(DigimonEntity cd){
        this.digimon = cd;
    }

    public EvolutionCondition(String cd){
        this.evolution = cd;
    }

    public EvolutionCondition setDigimon(DigimonEntity cd){
        this.digimon = cd;
        return this;
    }

    public LinkedList<EvolutionCondition> conditions = new LinkedList<>();

    public boolean meetsConditions(){
        return alwaysTrue || conditions.stream().allMatch(EvolutionCondition::meetsConditions);
    }

    public String getEvolution(){
        return evolution;
    }

    public EvolutionCondition setRank(String rank){
        this.rank = rank;
        return this;
    }

    public String getRank(){
        return rank;
    }

    public EvolutionCondition moodCheck(String mood){
        conditions.add(new MoodEvolutionCondition(digimon, mood));
        return this;
    }

    //dragon-0 beast-1 insectplant-2 aquan-3 wind-4 machine-5 earth-6 nightmare-7 holy-8

    public EvolutionCondition xpOver(int xpId, int min){
        conditions.add(new SpecificXpOverCondition(digimon, xpId, min));
        return this;
    }

    public EvolutionCondition maxMistakes(int max){
        conditions.add(new MaxCareMistakesCondition(digimon, max));
        return this;
    }

    public EvolutionCondition minWins(int min){
        conditions.add(new MinWinsCondition(digimon, min));
        return this;
    }

    public EvolutionCondition itemAmount(Item item, int min){
        conditions.add(new ItemAmountCondition(digimon, item, min));
        return this;
    }

    public EvolutionCondition alwaysCan(){
        this.alwaysTrue = true;
        return this;
    }

    public void renderCondition(GuiGraphics guiGraphics, int x, int y){
        if(!this.meetsConditions())
            guiGraphics.drawString(Minecraft.getInstance().font, "-", x - 4, y+3,CommonColors.RED);
    }

    public int getGuiHeight(){
        return 11;
    }

    public void preEvolutionEffects(DigimonEntity digimon){}
}


class SpecificXpOverCondition extends EvolutionCondition {
    private final int xpId;
    private final int min;
    public SpecificXpOverCondition(DigimonEntity cd, int xpId, int min) {super(cd);this.xpId = xpId;this.min = min;}

    @Override
    public boolean meetsConditions(){return digimon.getSpecificGainedXps(xpId) >= min;}

    @Override
    public void renderCondition(GuiGraphics guiGraphics, int x, int y) {
        guiGraphics.blit(new ResourceLocation(TheDigiMod.MOD_ID, "textures/gui/condition_xp.png"),
                x,y,0,0,69,11, 69,11);

        guiGraphics.blit(new ResourceLocation(TheDigiMod.MOD_ID, "textures/item/"+ DigiviceScreenStats.getXpItem(xpId) +".png"),
                x+2,y,0,0,12,12, 12,12);

        guiGraphics.drawString(Minecraft.getInstance().font, ">"+ min, x+16, y+3,CommonColors.WHITE);

        super.renderCondition(guiGraphics, x, y);
    }
}

class MoodEvolutionCondition extends EvolutionCondition {
    private final String mood;
    public MoodEvolutionCondition(DigimonEntity cd, String mood) {super(cd);this.mood = mood;}

    @Override
    public boolean meetsConditions(){return digimon.moodManager.getMood().contains(mood);}

    @Override
    public void renderCondition(GuiGraphics guiGraphics, int x, int y) {
        guiGraphics.blit(new ResourceLocation(TheDigiMod.MOD_ID, "textures/gui/condition_mood.png"),
                x,y,0,0,69,11, 69,11);
        guiGraphics.drawString(Minecraft.getInstance().font, mood, x+31, y+3, digimon.moodManager.getMoodColor(mood));

        super.renderCondition(guiGraphics, x, y);
    }
}

class MaxCareMistakesCondition extends EvolutionCondition {
    private final int max;
    public MaxCareMistakesCondition(DigimonEntity cd, int max) {super(cd);this.max = max;}

    @Override
    public boolean meetsConditions(){return digimon.getCareMistakesStat() <= max;}

    @Override
    public void renderCondition(GuiGraphics guiGraphics, int x, int y) {
        guiGraphics.blit(new ResourceLocation(TheDigiMod.MOD_ID, "textures/gui/condition_mistakes.png"),
                x,y,0,0,69,11, 69,11);
        guiGraphics.drawString(Minecraft.getInstance().font, (max == 0 ?"=":"<")+ max, x+45, y+3,CommonColors.WHITE);

        super.renderCondition(guiGraphics, x, y);
    }
}

class MinWinsCondition extends EvolutionCondition {
    private final int min;
    public MinWinsCondition(DigimonEntity cd, int min) {super(cd);this.min = min;}

    @Override
    public boolean meetsConditions(){return digimon.getBattlesStat() >= min;}

    @Override
    public void renderCondition(GuiGraphics guiGraphics, int x, int y) {
        guiGraphics.blit(new ResourceLocation(TheDigiMod.MOD_ID, "textures/gui/condition_wins.png"),
                x,y,0,0,69,11, 69,11);
        guiGraphics.drawString(Minecraft.getInstance().font, ">"+ min, x+25, y+3,CommonColors.WHITE);

        super.renderCondition(guiGraphics, x, y);
    }
}

class ItemAmountCondition extends EvolutionCondition {
    private final int min;
    private final ItemStack item;
    public ItemAmountCondition(DigimonEntity cd, Item item, int min) {super(cd) ;this.item = new ItemStack(item) ;this.min = min;}

    @Override
    public boolean meetsConditions() {
        AtomicBoolean result = new AtomicBoolean(false);

        digimon.getCapability(ForgeCapabilities.ITEM_HANDLER).ifPresent(handler -> {
            for (int i = 0; i < handler.getSlots(); i++) {
                ItemStack stack = handler.getStackInSlot(i);
                if (!stack.isEmpty() && stack.is(item.getItem()) && stack.getCount() >= min) {
                    result.set(true);
                    break;
                }
            }
        });

        return result.get();
    }


    @Override
    public void renderCondition(GuiGraphics guiGraphics, int x, int y) {

        int absY = y-5;

        guiGraphics.blit(new ResourceLocation(TheDigiMod.MOD_ID, "textures/gui/condition_xp.png"),
                x,absY,0,0,69,16, 69,16);
        guiGraphics.drawString(Minecraft.getInstance().font, "x"+ min, x+25, y,CommonColors.WHITE);
        guiGraphics.renderItem(item, x + 7, absY + 2);

        super.renderCondition(guiGraphics, x, absY);
    }

    @Override
    public int getGuiHeight() {
        return 16;
    }

    @Override
    public void preEvolutionEffects(DigimonEntity digimon) {
        digimon.getCapability(ForgeCapabilities.ITEM_HANDLER).ifPresent(handler -> {
            for (int i = 0; i < handler.getSlots(); i++) {
                ItemStack stack = handler.getStackInSlot(i);
                if (!stack.isEmpty() && stack.is(item.getItem()) && stack.getCount() >= min) {
                    stack.shrink(min);
                    break;
                }
            }
        });
    }
}




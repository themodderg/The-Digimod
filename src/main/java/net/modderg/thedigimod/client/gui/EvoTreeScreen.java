package net.modderg.thedigimod.client.gui;


import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.mojang.blaze3d.platform.InputConstants;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import net.modderg.thedigimod.TheDigiMod;
import net.modderg.thedigimod.client.packet.CToSGetTreeStringsPacket;
import net.modderg.thedigimod.server.entity.CustomDigimon;
import net.modderg.thedigimod.server.packet.PacketInit;
import org.jetbrains.annotations.NotNull;

import java.util.Set;

@OnlyIn(Dist.CLIENT)
public class EvoTreeScreen extends Screen {

    //DO NOT DELETE BRO
    public void handleDelayedNarration() {}
    public void triggerImmediateNarration() {}
    @Override public boolean isPauseScreen() {
        return false;
    }

    public String treeString;
    public CustomDigimon targetDigimon;
    int guiOffset = 0;
    int treeSize = 0;

    public EvoTreeScreen(Component p_96550_, CustomDigimon targetDigimon) {
        super(p_96550_);
        this.targetDigimon = targetDigimon;
    }

    @Override
    public void render(@NotNull GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTicks) {

        Minecraft minecraft = this.getMinecraft();
        if (minecraft == null) return;

        renderEvoTree(guiGraphics);

        super.render(guiGraphics, mouseX, mouseY, partialTicks);
    }

    @Override
    public boolean keyPressed(int keyCode, int scanCode, int p_96554_) {
        if (keyCode == InputConstants.KEY_UP || keyCode == InputConstants.KEY_W)
            guiOffset = Math.max(height/2 - treeSize, guiOffset - 3);
        if (keyCode == InputConstants.KEY_DOWN|| keyCode == InputConstants.KEY_S)
            guiOffset = Math.min(0, guiOffset + 3);

        return super.keyPressed(keyCode, scanCode, p_96554_);
    }

    @Override
    public boolean mouseScrolled(double p_94686_, double p_94687_, double delta) {
        if (delta < 0)
            guiOffset = Math.max(height/2 - treeSize, guiOffset - 3);
        else if (delta > 0)
            guiOffset = Math.min(0, guiOffset + 3);


        return super.mouseScrolled(p_94686_, p_94687_, delta);
    }

    static final ResourceLocation LINE_GRAPH = new ResourceLocation(TheDigiMod.MOD_ID, "textures/gui/line_graph.png");

    public ResourceLocation getSpeciesLocation(String species) {
        return new ResourceLocation(TheDigiMod.MOD_ID,"textures/icons/" + species + ".png");
    }

    public void renderEvoTree(GuiGraphics graphics) {

        if(treeString == null)
            PacketInit.sendToServer(new CToSGetTreeStringsPacket(targetDigimon.getLowerCaseSpecies(), this.getMinecraft().player.getStringUUID()));

        if(treeString == null)
            return;

        JsonObject json = JsonParser.parseString(treeString).getAsJsonObject();

        String[] preEvos = targetDigimon.getPreEvos();

        for (int i = preEvos.length - 1; i >= 0; i--) {
            JsonObject newObj = new JsonObject();
            newObj.add(preEvos[i], json);
            json = newObj;
        }

        treeSize = buildTreeOverlay(graphics, preEvos.length ==0 ? targetDigimon.getLowerCaseSpecies():preEvos[0], json, (width - 176)/2, height/4 + guiOffset);
    }

    public int buildTreeOverlay(GuiGraphics graphics, String name, JsonObject json, int x, int y){

        JsonObject jsonObj = json.getAsJsonObject(name);
        Set<String> entries = jsonObj.keySet();
        int treeHeight = 0;
        for (String evo: entries)
            treeHeight += buildTreeOverlay(graphics, evo, jsonObj, x + 44, y + treeHeight);

        renderDigimonBlockAt(graphics, name, x, y);
        return entries.isEmpty() ? 22 : treeHeight;
    }

    public void renderDigimonBlockAt(GuiGraphics graphics, String name, int x, int y){
        graphics.blit(LINE_GRAPH, x - 11, y - 11,0, 66, 22, 22, 22, 132, 66);
        graphics.blit(getSpeciesLocation(name), x - 10, y - 10, 0, 0, 20, 20, 20, 20);
    }
}

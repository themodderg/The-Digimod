package net.modderg.thedigimod.client.gui;


import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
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

import java.util.ArrayList;
import java.util.List;

@OnlyIn(Dist.CLIENT)
public class EvoTreeScreen extends Screen {

    //DO NOT DELETE BRO
    public void handleDelayedNarration() {}
    public void triggerImmediateNarration() {}

    protected EvoTreeScreen(Component p_96550_) {
        super(p_96550_);
    }

    public String treeString;
    public CustomDigimon targetDigimon;

    public EvoTreeScreen(Component p_96550_, CustomDigimon targetDigimon) {
        super(p_96550_);
        this.targetDigimon = targetDigimon;
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }

    @Override
    public void render(@NotNull GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTicks) {

        Minecraft minecraft = this.getMinecraft();
        if (minecraft == null) return;

        int height = minecraft.getWindow().getGuiScaledHeight();
        int width = minecraft.getWindow().getGuiScaledWidth();

        renderEvoTree(guiGraphics, width, height);

        super.render(guiGraphics, mouseX, mouseY, partialTicks);
    }

    // agumon{greymon{metalgreymon},tyrannomon{metaltyrannomon, mametyramon}}

    public ResourceLocation getSpeciesLocation(String species) {
        return new ResourceLocation(TheDigiMod.MOD_ID,"textures/icons/" + species + ".png");
    }

    public void renderEvoTree(GuiGraphics graphics, int width, int height) {

        if(treeString == null)
            PacketInit.sendToServer(new CToSGetTreeStringsPacket(targetDigimon.getLowerCaseSpecies(), this.getMinecraft().player.getStringUUID()));

        if(treeString == null)
            return;

        JsonObject json = JsonParser.parseString(treeString).getAsJsonObject();

        String name = json.keySet().toArray()[0].toString();
        graphics.blit(getSpeciesLocation(name), width/2, height/2, 0, 0, 20, 20, 20, 20);
    }

}

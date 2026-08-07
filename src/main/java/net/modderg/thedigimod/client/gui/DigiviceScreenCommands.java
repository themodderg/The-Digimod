package net.modderg.thedigimod.client.gui;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.components.ImageButton;
import net.minecraft.client.gui.components.Tooltip;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.Entity;
import net.modderg.thedigimod.TheDigiMod;
import net.modderg.thedigimod.client.packet.*;
import net.modderg.thedigimod.server.TDConfig;
import net.modderg.thedigimod.server.entity.DigimonEntity;
import net.modderg.thedigimod.server.packet.PacketInit;
import net.modderg.thedigimod.server.sound.DigiSounds;

public class DigiviceScreenCommands {

    public static void renderCommands(DigiviceScreen screen, Entity target) {

        if(screen.size < 100)
            screen.size++;

        // Attack is not a per-digimon command like the rest: it tells EVERY
        // owned digimon in range to target whatever `entity` resolves to.
        // Never offer it against your own tamed digimon — that's a
        // self/sibling-aggro command, not a useful action, and would only
        // be a no-op today because DigimonEntity#setTarget blocks
        // same-owner targets server-side.
        if (!(target instanceof DigimonEntity ownDigimon && ownDigimon.isOwnedBy(Minecraft.getInstance().player))) {
            renderCommandAttackButton(screen, target);
        }
        renderCommandSitButton(screen, target);
        renderFollowButton(screen, target);
        renderCommandFlyButton(screen, target);
        renderCommandEatButton(screen, target);
        renderCommandTpButton(screen, target);
        renderCommandWanderButton(screen, target);
        renderCommandWorkButton(screen, target);
        renderCommandInventoryButton(screen, target);
        if(target instanceof DigimonEntity digimon){
            if(digimon.isOwnedBy(Minecraft.getInstance().player))
                renderCommandMemoryButton(screen, target);
            renderCommandLineButton(screen, target);
        }

        renderCommandRadiusSlider(screen);
    }

    private static final int RADIUS_SLIDER_WIDTH = 90;
    private static final int RADIUS_SLIDER_MARGIN = 6;

    /**
     * Top-right, same row as the top-left command buttons: how far the
     * "affect every owned digimon nearby" fallback searches. See
     * {@link CommandRadiusSlider} for the block-range mapping.
     */
    public static void renderCommandRadiusSlider(DigiviceScreen screen) {
        int screenWidth = Minecraft.getInstance().getWindow().getGuiScaledWidth();
        int x = screenWidth - RADIUS_SLIDER_WIDTH - RADIUS_SLIDER_MARGIN;
        int y = 2;

        screen.addRenderableWidget(new CommandRadiusSlider(x, y, RADIUS_SLIDER_WIDTH, 20));
    }


    private static final ResourceLocation ATTACKBUTTON =new ResourceLocation(TheDigiMod.MOD_ID, "textures/gui/button_attack.png");
    public static void renderCommandAttackButton(DigiviceScreen screen, Entity entity) {

        ImageButton attButton = new CommandImageButton(2, 2, 20, 20, 0, 0, 0, ATTACKBUTTON, 20, 20,
                (button) -> {
                    // Belt-and-suspenders: renderCommands() already hides this
                    // button for an owned target, but guard here too in case
                    // this method is ever called directly.
                    if (entity instanceof DigimonEntity ownDigimon && ownDigimon.isOwnedBy(Minecraft.getInstance().player))
                        return;
                    Minecraft.getInstance().gui.setOverlayMessage(Component.literal("attack!"), false);
                    Minecraft.getInstance().player.playNotifySound(DigiSounds.COMMAND_SOUND.get(), SoundSource.PLAYERS, 0.25F, 1.0F);
                    if(entity != null)
                        PacketInit.sendToServer(new CToSAttackCommandPacket(entity.getId()));
        });

        attButton.setTooltip(Tooltip.create(Component.translatable("tooltip.thedigimod.command.attack")));
        screen.addRenderableWidget(attButton);
    }

    private static final ResourceLocation SITBUTTON =new ResourceLocation(TheDigiMod.MOD_ID, "textures/gui/button_sit.png");
    public static void renderCommandSitButton(DigiviceScreen screen, Entity entity) {

        ImageButton attButton = new CommandImageButton(24, 2, 20, 20, 0, 0, 0, SITBUTTON, 20, 20,
                (button) -> {
                    Minecraft.getInstance().gui.setOverlayMessage(Component.literal("sit!"), false);
                    PacketInit.sendToServer(new CToSSitCommandPacket(entity != null ? entity.getId() : -1));
                    Minecraft.getInstance().player.playNotifySound(DigiSounds.COMMAND_SOUND.get(), SoundSource.PLAYERS, 0.25F, 1.0F);
                });

        attButton.setTooltip(Tooltip.create(Component.translatable("tooltip.thedigimod.command.sit")));
        screen.addRenderableWidget(attButton);
    }

    private static final ResourceLocation FOLLOWBUTTON =new ResourceLocation(TheDigiMod.MOD_ID, "textures/gui/button_stand.png");
    public static void renderFollowButton(DigiviceScreen screen, Entity entity) {

        ImageButton attButton = new CommandImageButton(46, 2, 20, 20, 0, 0, 0, FOLLOWBUTTON, 20, 20,
                (button) -> {
                    Minecraft.getInstance().gui.setOverlayMessage(Component.literal("follow me!"), false);
                    PacketInit.sendToServer(new CToSStandCommandPacket(entity != null ? entity.getId() : -1));
                    Minecraft.getInstance().player.playNotifySound(DigiSounds.COMMAND_SOUND.get(), SoundSource.PLAYERS, 0.25F, 1.0F);
                });

        attButton.setTooltip(Tooltip.create(Component.translatable("tooltip.thedigimod.command.follow")));
        screen.addRenderableWidget(attButton);
    }

    private static final ResourceLocation FLYBUTTON =new ResourceLocation(TheDigiMod.MOD_ID, "textures/gui/button_fly.png");
    public static void renderCommandFlyButton(DigiviceScreen screen, Entity entity) {

        ImageButton attButton = new CommandImageButton(35, 24, 20, 20, 0, 0, 0, FLYBUTTON, 20, 20,
                (button) -> {
                    Minecraft.getInstance().gui.setOverlayMessage(Component.literal("fly!"), false);
                    PacketInit.sendToServer(new CToSFlyCommandPacket(entity != null ? entity.getId() : -1));
                    Minecraft.getInstance().player.playNotifySound(DigiSounds.COMMAND_SOUND.get(), SoundSource.PLAYERS, 0.25F, 1.0F);
                });

        attButton.setTooltip(Tooltip.create(Component.translatable("tooltip.thedigimod.command.fly")));
        screen.addRenderableWidget(attButton);
    }

    private static final ResourceLocation EATBUTTON =new ResourceLocation(TheDigiMod.MOD_ID, "textures/gui/button_eat.png");
    public static void renderCommandEatButton(DigiviceScreen screen, Entity entity) {

        ImageButton attButton = new CommandImageButton(13, 24, 20, 20, 0, 0, 0, EATBUTTON, 20, 20,
                (button) -> {
                    Minecraft.getInstance().gui.setOverlayMessage(Component.literal("take some food"), false);
                    PacketInit.sendToServer(new CToSEatCommandPacket(entity != null ? entity.getId() : -1));
                    Minecraft.getInstance().player.playNotifySound(DigiSounds.COMMAND_SOUND.get(), SoundSource.PLAYERS, 0.25F, 1.0F);
                });

        attButton.setTooltip(Tooltip.create(Component.translatable("tooltip.thedigimod.command.eat")));
        screen.addRenderableWidget(attButton);
    }

    private static final ResourceLocation TELEPORTBUTTON =new ResourceLocation(TheDigiMod.MOD_ID, "textures/gui/button_teleport.png");
    public static void renderCommandTpButton(DigiviceScreen screen, Entity entity) {

        ImageButton attButton = new CommandImageButton(57, 24, 20, 20, 0, 0, 0, TELEPORTBUTTON, 20, 20,
                (button) -> {
                    Minecraft.getInstance().gui.setOverlayMessage(Component.literal("come here!"), false);
                    PacketInit.sendToServer(new CToSTpCommandPacket(entity != null ? entity.getId() : -1));
                    Minecraft.getInstance().player.playNotifySound(DigiSounds.COMMAND_SOUND.get(), SoundSource.PLAYERS, 0.25F, 1.0F);
                });

        attButton.setTooltip(Tooltip.create(Component.translatable("tooltip.thedigimod.command.teleport")));
        screen.addRenderableWidget(attButton);
    }

    private static final ResourceLocation WANDERBUTTON =new ResourceLocation(TheDigiMod.MOD_ID, "textures/gui/button_wander.png");
    public static void renderCommandWanderButton(DigiviceScreen screen, Entity entity) {

        ImageButton attButton = new CommandImageButton(68, 2, 20, 20, 0, 0, 0, WANDERBUTTON, 20, 20,
                (button) -> {
                    Minecraft.getInstance().gui.setOverlayMessage(Component.literal("you can wander"), false);
                    PacketInit.sendToServer(new CToSWanderCommandPacket(entity != null ? entity.getId() : -1));
                    Minecraft.getInstance().player.playNotifySound(DigiSounds.COMMAND_SOUND.get(), SoundSource.PLAYERS, 0.25F, 1.0F);
                });

        attButton.setTooltip(Tooltip.create(Component.translatable("tooltip.thedigimod.command.wander")));
        screen.addRenderableWidget(attButton);
    }

    private static final ResourceLocation WORKBUTTON =new ResourceLocation(TheDigiMod.MOD_ID, "textures/gui/button_work.png");
    public static void renderCommandWorkButton(DigiviceScreen screen, Entity entity) {

                ImageButton attButton = new CommandImageButton(79, 24, 20, 20, 0, 0, 0, WORKBUTTON, 20, 20,
                (button) -> {
                    Minecraft.getInstance().gui.setOverlayMessage(Component.literal("go work!"), false);
                    PacketInit.sendToServer(new CToSWorkCommandPacket(entity != null ? entity.getId() : -1));
                    Minecraft.getInstance().player.playNotifySound(DigiSounds.COMMAND_SOUND.get(), SoundSource.PLAYERS, 0.25F, 1.0F);
                });

        attButton.setTooltip(Tooltip.create(Component.translatable("tooltip.thedigimod.command.work")));
        screen.addRenderableWidget(attButton);
    }

    private static final ResourceLocation CHESTBUTTON =new ResourceLocation(TheDigiMod.MOD_ID, "textures/gui/button_chest.png");
    public static void renderCommandInventoryButton(DigiviceScreen screen, Entity entity) {

                ImageButton attButton = new CommandImageButton(90, 2, 20, 20, 0, 0, 0, CHESTBUTTON, 20, 20,
                (button) -> {
                    PacketInit.sendToServer(new CToSOpenDigiInventoryPacket(entity != null ? entity.getId() : -1));
                    Minecraft.getInstance().player.playNotifySound(DigiSounds.COMMAND_SOUND.get(), SoundSource.PLAYERS, 0.25F, 1.0F);
                });

        attButton.setTooltip(Tooltip.create(Component.translatable("tooltip.thedigimod.command.inventory")));
        screen.addRenderableWidget(attButton);
    }


    private static final ResourceLocation MEMORYBUTTON =new ResourceLocation(TheDigiMod.MOD_ID, "textures/gui/button_memory.png");

    public static void renderCommandMemoryButton(DigiviceScreen screen, Entity cd) {

        ImageButton attButton = new CommandImageButton(2, 46, 20, 20, 0, 0, 0, MEMORYBUTTON, 20, 20,
                (button) -> {
                    Minecraft.getInstance().setScreen(null);
                    PacketInit.sendToServer(new CToSMemorySpawnCommandPacket(cd.getId()));
                    Minecraft.getInstance().player.playNotifySound(DigiSounds.COMMAND_SOUND.get(), SoundSource.PLAYERS, 0.25F, 1.0F);
                });

        attButton.setTooltip(Tooltip.create(Component.translatable("tooltip.thedigimod.command.memory")));
        screen.addRenderableWidget(attButton);
    }


    private static final ResourceLocation LINEBUTTON =new ResourceLocation(TheDigiMod.MOD_ID, "textures/gui/button_line.png");
    public static void renderCommandLineButton(DigiviceScreen screen, Entity cd) {

        ImageButton attButton = new CommandImageButton(24, 46, 20, 20, 0, 0, 0, LINEBUTTON, 20, 20,
                (button) -> Minecraft.getInstance().setScreen(new DigiviceEvoTreeScreen(Component.empty(), (DigimonEntity) cd)));

        attButton.setTooltip(Tooltip.create(Component.translatable("tooltip.thedigimod.command.line")));
        screen.addRenderableWidget(attButton);
    }
}

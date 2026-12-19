package net.modderg.thedigimod.server.item.custom;

import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import net.modderg.thedigimod.TheDigiMod;
import net.modderg.thedigimod.server.advancements.TDAdvancements;
import net.modderg.thedigimod.server.entity.DigimonEntity;
import net.modderg.thedigimod.server.entity.managers.EvolutionCondition;
import net.modderg.thedigimod.server.events.EventsBus;
import net.modderg.thedigimod.server.sound.DigiSounds;

/**
 * Base class for "slide evolution" items — right-click an owned Digimon to
 * instantly evolve it, bypassing the normal level/condition-based evolution
 * tree. Which item triggers which evolution is entirely data-driven: it's
 * just a regular {@code EvolutionCondition} entry in
 * {@link DigimonEntity#evolutionConditions} whose {@code trigger_item}
 * matches this item's own registry name — see
 * {@code DigimonJsonDataManager} for the JSON schema.
 *
 * <p>Any item — from this mod or another — becomes a slide-evolution trigger
 * just by extending this class (for its own particle effect / advancement
 * hook) and having a matching {@code trigger_item} entry in the target
 * digimon's JSON. {@code DigitronItem} is just the first such item, not a
 * special case in this logic. A trigger-item evolution can still carry
 * normal conditions (mood/xp/wins/item amount/...) — those gate whether the
 * item is allowed to work yet, they just never make the evolution happen on
 * their own (see {@link EvolutionCondition#requiresActiveTrigger()}).</p>
 */
public class EvolutionTriggerItem extends DigimonItem {

    RegistryObject<SimpleParticleType> particle;

    public EvolutionTriggerItem(Properties p_41383_, RegistryObject<SimpleParticleType> p) {
        super(p_41383_);
        particle = p;
    }

    @Override
    public InteractionResult interactLivingEntity(ItemStack item, Player player, LivingEntity entity, InteractionHand hand) {
        if(entity instanceof DigimonEntity cd){
            spawnEvoParticles(new UseOnContext(player, hand, new BlockHitResult(entity.position(), player.getDirection(), entity.blockPosition(), true)), entity.blockPosition());
            trySlideEvolve(item, player, cd);
        }
        return super.interactLivingEntity(item, player, entity, hand);
    }

    /**
     * Looks for an {@code evolutionConditions} entry on the target digimon
     * whose trigger item matches this item AND whose (optional) extra
     * conditions are currently met, and if found, performs the evolution.
     * No-op otherwise — subclasses don't need to override anything to
     * participate.
     */
    protected void trySlideEvolve(ItemStack item, Player player, DigimonEntity cd) {
        if (cd.getOwner() == null || !cd.isOwnedBy(player)) return;

        ResourceLocation itemId = ForgeRegistries.ITEMS.getKey(this);
        if (itemId == null) return;

        EvolutionCondition trigger = findTriggerCondition(cd, itemId.toString());
        if (trigger == null) return;

        DigimonEntity evoD = (DigimonEntity) ForgeRegistries.ENTITY_TYPES
                .getValue(new ResourceLocation(TheDigiMod.MOD_ID, trigger.getEvolution()))
                .create(cd.level());
        evoD.copyOtherDigiAndData(cd);
        // Slide evolution preserves the digimon's current rank as-is (unlike
        // normal evolution, which reassigns it from the condition) — it
        // corrupts the form, not the power tier.
        evoD.setRank(cd.getRank());

        for (EvolutionCondition sub : trigger.conditions)
            sub.preEvolutionEffects(cd);

        cd.level().addFreshEntity(evoD);
        cd.remove(Entity.RemovalReason.UNLOADED_TO_CHUNK);
        cd.playSound(DigiSounds.DIGITRON_SOUND.get(), 0.25F, 1.0F);
        if (player instanceof ServerPlayer sPlayer) {
            TDAdvancements.grantAdvancement(sPlayer, TDAdvancements.DIGITRON_EVO);
            EventsBus.unlockDigimonSpecies(sPlayer, evoD.getLowerCaseSpecies());
        }
    }

    private static EvolutionCondition findTriggerCondition(DigimonEntity cd, String itemId) {
        for (EvolutionCondition c : cd.evolutionConditions)
            if (itemId.equals(c.getTriggerItem()) && c.meetsConditions())
                return c;
        return null;
    }

    protected void spawnEvoParticles(UseOnContext pContext, BlockPos positionClicked) {
        for(int i = 0; i < 360; i++) {
            if(i % 20 == 0) {
                pContext.getLevel().addParticle(particle.get(),
                        positionClicked.getX() + 0.75d, positionClicked.getY(), positionClicked.getZ() + 0.75d,
                        Math.cos(i) * 0.15d, 0.15d, Math.sin(i) * 0.15d);
            }
        }
    }
}

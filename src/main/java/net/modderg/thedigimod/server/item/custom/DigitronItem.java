package net.modderg.thedigimod.server.item.custom;

import net.minecraft.core.particles.SimpleParticleType;
import net.minecraftforge.registries.RegistryObject;

/**
 * The original slide-evolution item — now just a plain instance of
 * {@link EvolutionTriggerItem}. All the evolve-on-click logic lives in the
 * base class and is driven entirely by an {@code "evolutions"} entry in the
 * target digimon's JSON whose {@code "trigger_item"} is
 * {@code "thedigimod:black_digitron"} (this item's registry name). This
 * subclass exists only for its distinct name/registration entry, not for any
 * behavior of its own.
 */
public class DigitronItem extends EvolutionTriggerItem {
    public DigitronItem(Properties p_41383_, RegistryObject<SimpleParticleType> p) {
        super(p_41383_, p);
    }
}

package net.modderg.thedigimod.server.item.custom;

import net.minecraft.tags.DamageTypeTags;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraftforge.registries.RegistryObject;
import net.modderg.thedigimod.server.ModCommonConfigs;
import net.modderg.thedigimod.server.entity.DigimonEntity;
import org.jetbrains.annotations.NotNull;

import java.util.Objects;

public class BabyDigimonItem extends DigimonItem {

    private RegistryObject<? extends EntityType<?>> DimDigi;

    public BabyDigimonItem(Properties p_41383_, RegistryObject<? extends EntityType<?>> digimon) {
        super(p_41383_);
        DimDigi = digimon;
    }

    @Override
    public boolean canBeHurtBy(DamageSource source) {
        return super.canBeHurtBy(source) && !source.is(DamageTypeTags.IS_EXPLOSION) ;
    }

    @Override
    public @NotNull InteractionResult useOn(UseOnContext context) {
        ItemStack itemstack = context.getItemInHand();
        itemstack.shrink(1);
        DigimonEntity digi = (DigimonEntity) DimDigi.get().create(context.getLevel());
        digi.tame(Objects.requireNonNull(context.getPlayer()));
        digi.setPos(context.getPlayer().position());
        digi.setLives(ModCommonConfigs.MAX_DIGIMON_LIVES.get());
        context.getLevel().addFreshEntity(digi);
        return InteractionResult.CONSUME;
    }
}

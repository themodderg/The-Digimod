package net.modderg.thedigimod.server.projectiles;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.AbstractArrow;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.Vec3;
import net.modderg.thedigimod.server.entity.DigimonEntity;
import org.jetbrains.annotations.NotNull;

public class ProjectileSkyFallingDefault extends ProjectileDefault {

    protected double aoeRadius = 1.5D;

    public ProjectileSkyFallingDefault(EntityType<? extends AbstractArrow> p_36721_, Level p_36722_) {
        super(p_36721_, p_36722_);
    }

    public ProjectileSkyFallingDefault setAoeRadius(double radius) {
        this.aoeRadius = radius;
        return this;
    }

    @Override
    public void performRangedAttack(@NotNull DigimonEntity mob, @NotNull LivingEntity target) {

        this.setBaseDamage(mob.getCurrentLevel());

        this.setPos(new Vec3(target.position().x, target.position().y + 10, target.position().z));

        this.setOwner(mob);

        mob.level().addFreshEntity(this);
    }

    @Override
    protected void onHitBlock(@NotNull BlockHitResult hit) {
        if (!this.level().isClientSide() && this.getOwner() instanceof DigimonEntity cd) {
            AABB area = new AABB(hit.getBlockPos()).inflate(aoeRadius);
            for (LivingEntity entity : this.level().getEntitiesOfClass(LivingEntity.class, area)) {
                if (entity == this.getOwner()) continue;
                if (hurtNotDigimonTarget(entity)) {
                    if (!cd.isOwnedBy(entity)) {
                        onHitEffects.forEach(pe -> pe.applyEffects(entity));
                        superOnHitEntity(new EntityHitResult(entity));
                    }
                }
            }
        }
        super.onHitBlock(hit);
    }

    @Override
    public boolean isNoGravity() {
        return false;
    }
}

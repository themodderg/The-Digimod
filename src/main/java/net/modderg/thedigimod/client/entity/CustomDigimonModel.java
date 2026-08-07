package net.modderg.thedigimod.client.entity;

import net.minecraft.client.renderer.RenderType;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.modderg.thedigimod.TheDigiMod;
import net.modderg.thedigimod.server.entity.DigimonEntity;
import software.bernie.geckolib.cache.object.BakedGeoModel;
import software.bernie.geckolib.constant.DataTickets;
import software.bernie.geckolib.core.animatable.model.CoreGeoBone;
import software.bernie.geckolib.core.animation.AnimationController;
import software.bernie.geckolib.core.animation.AnimationState;
import software.bernie.geckolib.model.GeoModel;
import software.bernie.geckolib.model.data.EntityModelData;

import java.util.ArrayList;
import java.util.List;
import java.util.WeakHashMap;

public class CustomDigimonModel<D extends DigimonEntity> extends GeoModel<DigimonEntity> {

    private final WeakHashMap<BakedGeoModel, List<CoreGeoBone>> headBoneCache = new WeakHashMap<>();

    @Override
    public ResourceLocation getModelResource(DigimonEntity digimon) {
        return new ResourceLocation(TheDigiMod.MOD_ID, "geo/digimon/" +
                digimon.getLowerCaseSpecies()
                + ".geo.json");
    }

    @Override
    public ResourceLocation getTextureResource(DigimonEntity digimon) {
        return new ResourceLocation(TheDigiMod.MOD_ID, "textures/entities/" +
                digimon.getLowerCaseSpecies()
                + ".png");
    }

    @Override
    public ResourceLocation getAnimationResource(DigimonEntity digimon) {
        return new ResourceLocation(TheDigiMod.MOD_ID, "animations/" + digimon.animFileName + ".json");
    }

    @Override
    public void setCustomAnimations(DigimonEntity animatable, long instanceId, AnimationState<DigimonEntity> animationState) {
        if (!animatable.isControlledByLocalInstance()) {
            AnimationController<?> controller = animationState.getController();
            boolean isSleeping = controller != null &&
                    controller.getCurrentAnimation() != null &&
                    controller.getCurrentAnimation().animation().name().contains("sleep");

            if (!isSleeping) {
                EntityModelData entityData = animationState.getData(DataTickets.ENTITY_MODEL_DATA);
                float pitchRad = entityData.headPitch() * Mth.DEG_TO_RAD;
                float yawRad = entityData.netHeadYaw() * Mth.DEG_TO_RAD;

                BakedGeoModel baked = getBakedModel(getModelResource(animatable));
                List<CoreGeoBone> heads = headBoneCache.computeIfAbsent(baked, m -> {
                    List<CoreGeoBone> list = new ArrayList<>();
                    for (CoreGeoBone bone : getAnimationProcessor().getRegisteredBones()) {
                        if (bone.getName().toLowerCase().contains("head")) list.add(bone);
                    }
                    return list;
                });
                for (CoreGeoBone bone : heads) {
                    bone.setRotX(pitchRad);
                    bone.setRotY(yawRad);
                }
            }
        }

        super.setCustomAnimations(animatable, instanceId, animationState);
    }


    @Override
    public RenderType getRenderType(DigimonEntity animatable, ResourceLocation texture) {
        if(animatable.isEvolving())
            return CustomRenderType.getEvolvingBlend(texture);
        if(animatable.isTranslucent)
            return RenderType.entityTranslucent(texture);
        return super.getRenderType(animatable, texture);
    }
}
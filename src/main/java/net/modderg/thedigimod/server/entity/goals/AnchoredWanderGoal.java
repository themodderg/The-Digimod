package net.modderg.thedigimod.server.entity.goals;

import net.minecraft.core.BlockPos;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.ai.util.DefaultRandomPos;
import net.minecraft.world.phys.Vec3;
import net.modderg.thedigimod.server.entity.DigimonEntity;

import java.util.EnumSet;

public class AnchoredWanderGoal extends Goal {

    // Untamed digimon roam freely instead of tethering to a point - this is just
    // how far each random-walk attempt looks, same idea as vanilla's stroll goals.
    private static final int FREE_ROAM_DISTANCE = 10;

    private final DigimonEntity mob;
    private final double speed;
    private final double radius;
    private final double radiusSqr;

    private double px;
    private double py;
    private double pz;

    public AnchoredWanderGoal(DigimonEntity mob, double speed, double radius) {
        this.mob = mob;
        this.speed = speed;
        this.radius = radius;
        this.radiusSqr = radius * radius;
        this.setFlags(EnumSet.of(Flag.MOVE));
    }

    @Override
    public boolean canUse() {
        if (mob.getTarget() != null) return false;
        if (mob.isOrderedToSit()) return false;
        // Wild flyers spawn straight into movementID 2 ("flying", see
        // FlyingDigimonEntity#finalizeSpawn) and never reach -1 on their own -
        // let them free-roam from that state too instead of only grounded wilds.
        boolean wildFlying = !mob.isTame() && mob.isNoGravity();
        if (mob.getMovementID() != -1 && !wildFlying) return false;

        if (!mob.isTame())
            return tryFreeRoam(wildFlying);

        BlockPos anchor = mob.getWanderAnchor();
        if (anchor == null) {
            anchor = mob.blockPosition();
            mob.setWanderAnchor(anchor);
        }

        Vec3 anchorVec = Vec3.atCenterOf(anchor);
        boolean outside = mob.position().distanceToSqr(anchorVec) > radiusSqr;

        if (!outside && mob.getRandom().nextInt(60) != 0) return false;

        Vec3 dest;
        if (outside) {
            dest = anchorVec;
        } else {
            dest = DefaultRandomPos.getPosTowards(mob, (int) Math.max(1, radius), 1, anchorVec, Math.PI / 2D);
            if (dest == null) return false;
            if (dest.distanceToSqr(anchorVec) > radiusSqr) {
                Vec3 dir = dest.subtract(anchorVec).normalize().scale(radius);
                dest = anchorVec.add(dir);
            }
        }

        this.px = dest.x;
        this.py = dest.y;
        this.pz = dest.z;
        return true;
    }

    private boolean tryFreeRoam(boolean flying) {
        if (mob.getRandom().nextInt(60) != 0) return false;

        Vec3 dest;
        if (flying) {
            // DefaultRandomPos.getPos() rejects any candidate that isn't sitting
            // on a solid block (FlyingPathNavigation#isStableDestination requires
            // the point itself to be "standable"), which open sky essentially
            // never is - it silently returned null on every single attempt for a
            // genuinely airborne wild flyer. Pick a raw offset instead; there's no
            // "landing spot" requirement for free flight, just stay in bounds.
            int minY = mob.level().getMinBuildHeight() + 2;
            int maxY = mob.level().getMaxBuildHeight() - 2;
            double x = mob.getX() + (mob.getRandom().nextDouble() * 2 - 1) * FREE_ROAM_DISTANCE;
            double y = Mth.clamp(mob.getY() + (mob.getRandom().nextDouble() * 2 - 1) * FREE_ROAM_DISTANCE, minY, maxY);
            double z = mob.getZ() + (mob.getRandom().nextDouble() * 2 - 1) * FREE_ROAM_DISTANCE;
            dest = new Vec3(x, y, z);
        } else {
            dest = DefaultRandomPos.getPos(mob, FREE_ROAM_DISTANCE, 1);
            if (dest == null) return false;
        }

        this.px = dest.x;
        this.py = dest.y;
        this.pz = dest.z;
        return true;
    }

    private static final double ARRIVE_DISTANCE_SQR = 1.0D;

    @Override
    public boolean canContinueToUse() {
        boolean wildFlying = !mob.isTame() && mob.isNoGravity();
        boolean stillEnRoute = wildFlying
                ? mob.position().distanceToSqr(px, py, pz) > ARRIVE_DISTANCE_SQR
                : !mob.getNavigation().isDone();
        return stillEnRoute
                && mob.getTarget() == null
                && !mob.isOrderedToSit()
                && (mob.getMovementID() == -1 || wildFlying);
    }

    @Override
    public void start() {
        if (!mob.isTame() && mob.isNoGravity())
            return; // driven directly in tick() instead, see below
        mob.getNavigation().moveTo(px, py, pz, speed);
    }

    @Override
    public void tick() {
        // Wild flyers never had a working AI-only (no rider) flight path in this
        // mod - PathNavigation/MoveControl-based movement for them turned out to
        // silently produce zero net displacement in practice. Drive position
        // directly instead: nudge velocity toward the target every tick and
        // steer to face it, which sidesteps that machinery entirely.
        if (mob.isTame() || !mob.isNoGravity()) return;

        Vec3 toDest = new Vec3(px, py, pz).subtract(mob.position());
        double dist = toDest.length();
        if (dist < 1.0E-4) return;

        Vec3 dir = toDest.scale(1.0 / dist);
        double moveSpeed = speed * mob.getAttributeValue(Attributes.FLYING_SPEED);
        Vec3 newDelta = mob.getDeltaMovement().scale(0.6D).add(dir.scale(moveSpeed));
        mob.setDeltaMovement(newDelta);

        float yaw = (float) (Mth.atan2(toDest.z, toDest.x) * (180F / Math.PI)) - 90.0F;
        mob.setYRot(yaw);
        mob.yBodyRot = yaw;
        mob.yHeadRot = yaw;
    }

    @Override
    public void stop() {
        mob.getNavigation().stop();
    }
}

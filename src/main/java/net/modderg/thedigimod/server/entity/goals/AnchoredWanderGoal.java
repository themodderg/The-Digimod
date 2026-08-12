package net.modderg.thedigimod.server.entity.goals;

import net.minecraft.core.BlockPos;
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

        Vec3 dest = DefaultRandomPos.getPos(mob, FREE_ROAM_DISTANCE, flying ? FREE_ROAM_DISTANCE : 1);
        if (dest == null) return false;

        this.px = dest.x;
        this.py = dest.y;
        this.pz = dest.z;
        return true;
    }

    @Override
    public boolean canContinueToUse() {
        boolean wildFlying = !mob.isTame() && mob.isNoGravity();
        return !mob.getNavigation().isDone()
                && mob.getTarget() == null
                && !mob.isOrderedToSit()
                && (mob.getMovementID() == -1 || wildFlying);
    }

    @Override
    public void start() {
        mob.getNavigation().moveTo(px, py, pz, speed);
    }

    @Override
    public void stop() {
        mob.getNavigation().stop();
    }
}

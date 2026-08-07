package net.modderg.thedigimod.client.packet;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.phys.AABB;
import net.modderg.thedigimod.server.entity.DigimonEntity;

import java.util.ArrayList;
import java.util.List;

public final class CommandRange {

    // Vanilla sim-distance slider maxes at 32 chunks. At max we switch to "server-wide loaded".
    private static final int MAX_SIM_CHUNKS = 32;

    private CommandRange() {}

    public static <T extends DigimonEntity> List<T> ownedLoaded(ServerPlayer player, Class<T> cls) {
        int sim = player.serverLevel().getServer().getPlayerList().getSimulationDistance();
        List<T> results = new ArrayList<>();

        if (sim >= MAX_SIM_CHUNKS) {
            // Full-server sweep: every loaded chunk in every dimension.
            for (ServerLevel lvl : player.getServer().getAllLevels()) {
                for (Entity e : lvl.getAllEntities()) {
                    if (cls.isInstance(e)) {
                        T d = cls.cast(e);
                        if (d.isOwnedBy(player)) results.add(d);
                    }
                }
            }
        } else {
            // Radius scales with slider (chunks * 16 = blocks), min 16.
            int radius = Math.max(16, sim * 16);
            AABB area = new AABB(player.blockPosition()).inflate(radius);
            for (Entity e : player.serverLevel().getEntitiesOfClass(cls, area)) {
                T d = cls.cast(e);
                if (d.isOwnedBy(player)) results.add(d);
            }
        }
        return results;
    }

    public static List<DigimonEntity> ownedLoaded(ServerPlayer player) {
        return ownedLoaded(player, DigimonEntity.class);
    }
}

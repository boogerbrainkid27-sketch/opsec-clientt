package dev.opsec.modules;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.monster.Enemy;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

/** Shared targeting rules for the visual and combat modules. */
final class Targets {
    static final int PLAYER = 0xFFFF4060;
    static final int HOSTILE = 0xFFFFA030;

    static boolean wanted(Entity e, Entity self) {
        return e != self && e.isAlive() && !e.isSpectator() && (e instanceof Player || e instanceof Enemy);
    }

    static int color(Entity e) {
        return e instanceof Player ? PLAYER : HOSTILE;
    }

    /** Hitbox moved to where the entity is drawn this frame. */
    static AABB box(Entity e, float partialTick) {
        Vec3 offset = e.getPosition(partialTick).subtract(e.position());
        return e.getBoundingBox().move(offset);
    }
}

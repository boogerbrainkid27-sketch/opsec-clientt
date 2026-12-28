package dev.opsec.modules;

import net.minecraft.gizmos.GizmoStyle;
import net.minecraft.gizmos.Gizmos;
import net.minecraft.world.entity.Entity;

import dev.opsec.Module;

public class Esp extends Module {
    public Esp() { super("ESP", "Visual"); }

    @Override
    public void renderWorld(float partialTick) {
        for (Entity e : mc.level.entitiesForRendering()) {
            if (!Targets.wanted(e, mc.player)) continue;
            Gizmos.cuboid(Targets.box(e, partialTick), GizmoStyle.stroke(Targets.color(e), 2.0f)).setAlwaysOnTop();
        }
    }
}

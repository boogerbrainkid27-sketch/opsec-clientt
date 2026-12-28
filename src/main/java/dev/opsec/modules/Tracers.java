package dev.opsec.modules;

import net.minecraft.gizmos.Gizmos;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.Vec3;

import dev.opsec.Module;

public class Tracers extends Module {
    public Tracers() { super("Tracers", "Visual"); }

    @Override
    public void renderWorld(float partialTick) {
        // Start just in front of the crosshair so the line stays on screen.
        Vec3 start = mc.player.getEyePosition(partialTick).add(mc.player.getViewVector(partialTick));
        for (Entity e : mc.level.entitiesForRendering()) {
            if (!(e instanceof Player) || !Targets.wanted(e, mc.player)) continue;
            Gizmos.line(start, Targets.box(e, partialTick).getCenter(), Targets.color(e)).setAlwaysOnTop();
        }
    }
}

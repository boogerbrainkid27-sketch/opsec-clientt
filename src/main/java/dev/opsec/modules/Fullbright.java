package dev.opsec.modules;

import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;

import dev.opsec.Module;

public class Fullbright extends Module {
    private boolean added;

    public Fullbright() { super("Fullbright", "Visual"); }

    @Override
    public void tick() {
        // Client-side night vision. A real potion effect is left alone.
        var current = mc.player.getEffect(MobEffects.NIGHT_VISION);
        if (current == null || (added && current.getDuration() < 300)) {
            mc.player.addEffect(new MobEffectInstance(MobEffects.NIGHT_VISION, 400, 0, false, false, false));
            added = true;
        }
    }

    @Override
    protected void onDisable() {
        if (added && mc.player != null) mc.player.removeEffect(MobEffects.NIGHT_VISION);
        added = false;
    }
}

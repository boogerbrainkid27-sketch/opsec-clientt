package dev.opsec.modules;

import net.minecraft.client.KeyMapping;
import net.minecraft.world.phys.EntityHitResult;

import net.fabricmc.fabric.api.client.keymapping.v1.KeyMappingHelper;

import dev.opsec.Module;

public class TriggerBot extends Module {
    public TriggerBot() { super("TriggerBot", "Combat"); }

    @Override
    public void tick() {
        if (mc.gui.screen() != null || mc.player.isUsingItem()) return;
        if (!(mc.hitResult instanceof EntityHitResult hit) || !Targets.wanted(hit.getEntity(), mc.player)) return;
        // Wait for a full-strength hit, then press attack the same way the mouse would.
        if (mc.player.getAttackStrengthScale(0f) >= 1f) {
            KeyMapping.click(KeyMappingHelper.getBoundKeyOf(mc.options.keyAttack));
        }
    }
}

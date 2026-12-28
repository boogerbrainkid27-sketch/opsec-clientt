package dev.opsec.modules;

import net.minecraft.client.KeyMapping;
import net.minecraft.world.item.Items;

import net.fabricmc.fabric.api.client.keymapping.v1.KeyMappingHelper;

import dev.opsec.Module;

/** Moves a totem from the hotbar to the offhand using normal key presses. */
public class AutoTotem extends Module {
    private int previousSlot = -1;

    public AutoTotem() { super("AutoTotem", "Combat"); }

    @Override
    public void tick() {
        // Second tick: the swap has happened, so go back to the old slot.
        if (previousSlot >= 0) {
            mc.player.getInventory().setSelectedSlot(previousSlot);
            previousSlot = -1;
            return;
        }
        if (mc.gui.screen() != null || mc.player.getOffhandItem().is(Items.TOTEM_OF_UNDYING)) return;
        for (int slot = 0; slot < 9; slot++) {
            if (mc.player.getInventory().getItem(slot).is(Items.TOTEM_OF_UNDYING)) {
                previousSlot = mc.player.getInventory().getSelectedSlot();
                mc.player.getInventory().setSelectedSlot(slot);
                KeyMapping.click(KeyMappingHelper.getBoundKeyOf(mc.options.keySwapOffhand));
                return;
            }
        }
    }

    @Override
    protected void onDisable() {
        previousSlot = -1;
    }
}

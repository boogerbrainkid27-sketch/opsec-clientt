package dev.opsec.modules;

import dev.opsec.Module;

public class AutoSprint extends Module {
    public AutoSprint() { super("AutoSprint", "Movement"); }

    @Override
    public void tick() {
        if (mc.options.keyUp.isDown() && !mc.player.horizontalCollision
                && !mc.player.isShiftKeyDown() && !mc.player.isUsingItem()
                && mc.player.getFoodData().getFoodLevel() > 6) {
            mc.player.setSprinting(true);
        }
    }
}

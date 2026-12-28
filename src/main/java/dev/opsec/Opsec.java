package dev.opsec;

import com.mojang.blaze3d.platform.InputConstants;

import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.resources.Identifier;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keymapping.v1.KeyMappingHelper;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.level.LevelRenderEvents;

public class Opsec implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        KeyMapping.Category category = KeyMapping.Category.register(Identifier.fromNamespaceAndPath("opsec", "main"));
        KeyMapping menuKey = KeyMappingHelper.registerKeyMapping(
                new KeyMapping("key.opsec.menu", InputConstants.KEY_RSHIFT, category));

        Modules.load();

        ClientTickEvents.END_CLIENT_TICK.register(mc -> {
            while (menuKey.consumeClick()) {
                if (mc.gui.screen() == null) mc.gui.setScreen(new ClickGui());
            }
            if (mc.player == null || mc.level == null) return;
            for (Module m : Modules.ALL) {
                if (m.isEnabled()) m.tick();
            }
        });

        LevelRenderEvents.BEFORE_GIZMOS.register(context -> {
            Minecraft mc = Minecraft.getInstance();
            if (mc.player == null || mc.level == null) return;
            float partialTick = mc.getDeltaTracker().getGameTimeDeltaPartialTick(true);
            for (Module m : Modules.ALL) {
                if (m.isEnabled()) m.renderWorld(partialTick);
            }
        });

        HudElementRegistry.addLast(Identifier.fromNamespaceAndPath("opsec", "hud"), (graphics, delta) -> Hud.draw(graphics));
    }
}

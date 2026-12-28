package dev.opsec;

import java.util.Comparator;
import java.util.List;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;

final class Hud {
    /** Slowly cycling rainbow, offset per line. */
    static int rainbow(int offset) {
        float hue = ((System.currentTimeMillis() + offset * 150L) % 4000L) / 4000f;
        return 0xFF000000 | java.awt.Color.HSBtoRGB(hue, 0.55f, 1f);
    }

    static void draw(GuiGraphicsExtractor g) {
        Minecraft mc = Minecraft.getInstance();
        if (mc.player == null) return;

        if (Modules.WATERMARK.isEnabled()) {
            g.text(mc.font, "Opsec Client", 4, 4, rainbow(0), true);
        }

        if (Modules.ARRAY_LIST.isEnabled()) {
            List<String> names = Modules.ALL.stream()
                    .filter(m -> m.isEnabled() && !m.category.equals("Visual"))
                    .map(m -> m.name)
                    .sorted(Comparator.comparingInt((String s) -> mc.font.width(s)).reversed())
                    .toList();
            int y = 4;
            for (int i = 0; i < names.size(); i++) {
                int x = g.guiWidth() - mc.font.width(names.get(i)) - 4;
                g.fill(x - 3, y - 1, g.guiWidth(), y + 10, 0x90000000);
                g.text(mc.font, names.get(i), x, y, rainbow(i), true);
                y += 11;
            }
        }

        if (Modules.COORDS.isEnabled()) {
            String pos = String.format("XYZ %.1f %.1f %.1f", mc.player.getX(), mc.player.getY(), mc.player.getZ());
            g.text(mc.font, pos, 4, g.guiHeight() - 12, 0xFFFFFFFF, true);
        }
    }
}

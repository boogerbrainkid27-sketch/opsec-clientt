package dev.opsec;

import java.util.List;

import com.mojang.blaze3d.platform.InputConstants;

import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.network.chat.Component;

public class ClickGui extends Screen {
    private static final List<String> CATEGORIES = List.of("Combat", "Movement", "Visual");
    private static final int WIDTH = 90;
    private static final int ROW = 16;

    public ClickGui() {
        super(Component.literal("Opsec"));
    }

    @Override
    public void extractRenderState(GuiGraphicsExtractor g, int mouseX, int mouseY, float delta) {
        super.extractRenderState(g, mouseX, mouseY, delta);
        int x = 20;
        for (String category : CATEGORIES) {
            int y = 30;
            g.fill(x, y, x + WIDTH, y + ROW, 0xF0201030);
            g.text(font, category, x + 5, y + 4, Hud.rainbow(x / WIDTH), true);
            for (Module m : Modules.ALL) {
                if (!m.category.equals(category)) continue;
                y += ROW;
                boolean hover = inside(mouseX, mouseY, x, y);
                g.fill(x, y, x + WIDTH, y + ROW, m.isEnabled() ? 0xE07040C0 : hover ? 0xE0303040 : 0xE0151520);
                g.text(font, m.name, x + 5, y + 4, 0xFFFFFFFF, true);
            }
            x += WIDTH + 8;
        }
    }

    @Override
    public boolean mouseClicked(MouseButtonEvent event, boolean doubleClick) {
        if (event.button() == InputConstants.MOUSE_BUTTON_LEFT) {
            int x = 20;
            for (String category : CATEGORIES) {
                int y = 30;
                for (Module m : Modules.ALL) {
                    if (!m.category.equals(category)) continue;
                    y += ROW;
                    if (inside(event.x(), event.y(), x, y)) {
                        m.setEnabled(!m.isEnabled());
                        Modules.save();
                        return true;
                    }
                }
                x += WIDTH + 8;
            }
        }
        return super.mouseClicked(event, doubleClick);
    }

    private static boolean inside(double mx, double my, int x, int y) {
        return mx >= x && mx < x + WIDTH && my >= y && my < y + ROW;
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }
}

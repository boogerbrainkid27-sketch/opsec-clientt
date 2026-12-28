package dev.opsec;

import net.minecraft.client.Minecraft;

public abstract class Module {
    protected static final Minecraft mc = Minecraft.getInstance();

    public final String name;
    public final String category;
    private boolean enabled;

    protected Module(String name, String category) {
        this.name = name;
        this.category = category;
    }

    public boolean isEnabled() { return enabled; }

    public void setEnabled(boolean value) {
        if (enabled == value) return;
        enabled = value;
        if (!value) onDisable();
    }

    /** Runs every client tick while enabled and in a world. */
    public void tick() {}

    /** Runs every frame while enabled, for drawing in the world. */
    public void renderWorld(float partialTick) {}

    protected void onDisable() {}
}

package dev.opsec;

import java.io.IOException;
import java.io.Reader;
import java.io.Writer;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Properties;

import net.fabricmc.loader.api.FabricLoader;

import dev.opsec.modules.*;

public final class Modules {
    public static final Module WATERMARK = new Toggle("Watermark", "Visual");
    public static final Module ARRAY_LIST = new Toggle("ArrayList", "Visual");
    public static final Module COORDS = new Toggle("Coords", "Visual");

    public static final List<Module> ALL = List.of(
            WATERMARK, ARRAY_LIST, COORDS,
            new Esp(), new Tracers(), new Fullbright(),
            new TriggerBot(), new AutoTotem(),
            new AutoSprint());

    private static final Path FILE = FabricLoader.getInstance().getConfigDir().resolve("opsec.properties");

    public static void load() {
        Properties p = new Properties();
        if (Files.exists(FILE)) {
            try (Reader r = Files.newBufferedReader(FILE)) {
                p.load(r);
            } catch (IOException e) {
                System.err.println("[Opsec] Could not load config: " + e);
            }
        }
        for (Module m : ALL) {
            boolean byDefault = m == WATERMARK || m == ARRAY_LIST;
            m.setEnabled(Boolean.parseBoolean(p.getProperty(m.name, String.valueOf(byDefault))));
        }
    }

    public static void save() {
        Properties p = new Properties();
        for (Module m : ALL) p.setProperty(m.name, String.valueOf(m.isEnabled()));
        try (Writer w = Files.newBufferedWriter(FILE)) {
            p.store(w, "Opsec Client");
        } catch (IOException e) {
            System.err.println("[Opsec] Could not save config: " + e);
        }
    }

    /** A module that is only an on/off switch, read by the HUD. */
    private static final class Toggle extends Module {
        Toggle(String name, String category) { super(name, category); }
    }
}

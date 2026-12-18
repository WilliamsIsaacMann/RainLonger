package itamio.rainlonger;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

import java.io.IOException;
import java.io.Reader;
import java.io.Writer;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

/**
 * Loads and saves rainlonger.json. The active config is an immutable snapshot
 * swapped atomically on reload; invalid files leave the old one.
 */
public final class RainConfig {
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
    private static volatile RainRules.RawConfig current = RainRules.defaultConfig();

    private RainConfig() {
    }

    public static RainRules.RawConfig get() {
        return current;
    }

    public static boolean enabled() {
        RainRules.RawConfig cfg = current;
        return cfg.enabled == null || cfg.enabled.booleanValue();
    }

    public static double rainMultiplier() {
        RainRules.RawConfig cfg = current;
        return cfg.rain_multiplier == null ? 3.0 : cfg.rain_multiplier;
    }

    public static int minRainTicks() {
        RainRules.RawConfig cfg = current;
        return cfg.min_rain_ticks == null ? 0 : Math.max(0, cfg.min_rain_ticks);
    }

    public static int maxRainTicks() {
        RainRules.RawConfig cfg = current;
        return cfg.max_rain_ticks == null ? 0 : Math.max(0, cfg.max_rain_ticks);
    }

    public static boolean alwaysRain() {
        RainRules.RawConfig cfg = current;
        return cfg.always_rain != null && cfg.always_rain.booleanValue();
    }

    public static boolean neverRain() {
        RainRules.RawConfig cfg = current;
        return cfg.never_rain != null && cfg.never_rain.booleanValue();
    }

    /** Reads path, writing the default file first when it does not exist. */
    public static void load(Path path) {
        try {
            if (!Files.exists(path)) {
                save(path);
                return;
            }
            try (Reader reader = Files.newBufferedReader(path, StandardCharsets.UTF_8)) {
                RainRules.RawConfig cfg = GSON.fromJson(reader, RainRules.RawConfig.class);
                if (cfg != null) {
                    current = cfg;
                }
            }
        } catch (Exception e) {
            System.err.println("[Longer Rain] could not read " + path + ": " + e);
        }
    }

    public static void save(Path path) throws IOException {
        Path parent = path.getParent();
        if (parent != null) {
            Files.createDirectories(parent);
        }
        try (Writer writer = Files.newBufferedWriter(path, StandardCharsets.UTF_8)) {
            GSON.toJson(RainRules.defaultConfig(), writer);
        }
    }
}

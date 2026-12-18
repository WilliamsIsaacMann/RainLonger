package itamio.rainlonger;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.Level;

/** Extends, shortens or pins the rain duration (Fabric). */
public final class RainHandler {
    private static boolean wasRaining;

    private RainHandler() {
    }

    public static void onWorldTick(ServerLevel level) {
        if (level.dimension() != Level.OVERWORLD || !RainConfig.enabled()) {
            return;
        }
        boolean raining = level.isRaining();
        if (RainConfig.alwaysRain()) {
            if (!raining) {
                level.setWeatherParameters(0, RainRules.ENDLESS_TICKS, true, level.isThundering());
            }
            return;
        }
        if (RainConfig.neverRain()) {
            if (raining) {
                level.setWeatherParameters(RainRules.ENDLESS_TICKS, 0, false, false);
            }
            return;
        }
        if (raining && !wasRaining) {
            int base = RainRules.VANILLA_AVG_RAIN_TICKS;
            level.setWeatherParameters(0, RainRules.extendedDuration(
                    base,
                    RainConfig.rainMultiplier(),
                    RainConfig.minRainTicks(),
                    RainConfig.maxRainTicks()), true, level.isThundering());
        }
        wasRaining = raining;
    }
}

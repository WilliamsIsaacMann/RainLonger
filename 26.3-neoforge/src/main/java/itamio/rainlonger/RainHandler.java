package itamio.rainlonger;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.saveddata.WeatherData;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.neoforge.event.tick.LevelTickEvent;

/** Extends, shortens or pins the rain duration (NeoForge). */
public final class RainHandler {
    private boolean wasRaining;

    @SubscribeEvent
    public void onLevelTick(LevelTickEvent.Post event) {
        if (!(event.getLevel() instanceof ServerLevel)) {
            return;
        }
        ServerLevel level = (ServerLevel) event.getLevel();
        if (level.dimension() != Level.OVERWORLD || !RainConfig.enabled()) {
            return;
        }
        WeatherData weather = level.getWeatherData();
        boolean raining = weather.isRaining();
        if (RainConfig.alwaysRain()) {
            if (!raining) {
                weather.setRaining(true);
                weather.setRainTime(RainRules.ENDLESS_TICKS);
            }
            return;
        }
        if (RainConfig.neverRain()) {
            if (raining) {
                weather.setRaining(false);
                weather.setRainTime(1000);
            }
            return;
        }
        if (raining && !wasRaining) {
            int base = RainRules.VANILLA_AVG_RAIN_TICKS;
            weather.setRainTime(RainRules.extendedDuration(
                    base,
                    RainConfig.rainMultiplier(),
                    RainConfig.minRainTicks(),
                    RainConfig.maxRainTicks()));
        }
        wasRaining = raining;
    }
}

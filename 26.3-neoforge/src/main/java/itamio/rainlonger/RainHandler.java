package itamio.rainlonger;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.Level;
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
        boolean raining = level.isRaining();
        if (RainConfig.alwaysRain()) {
            if (!raining || level.getLevelData().getRainTime() < RainRules.ENDLESS_REFILL_BELOW) {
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
            int base = level.getLevelData().getRainTime();
            level.setWeatherParameters(0, RainRules.extendedDuration(
                    base,
                    RainConfig.rainMultiplier(),
                    RainConfig.minRainTicks(),
                    RainConfig.maxRainTicks()), true, level.isThundering());
        }
        wasRaining = raining;
    }
}

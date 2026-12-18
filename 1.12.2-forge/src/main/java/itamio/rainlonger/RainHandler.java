package itamio.rainlonger;

import net.minecraft.world.World;
import net.minecraft.world.storage.WorldInfo;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.gameevent.TickEvent;

/** Extends, shortens or pins the rain duration (1.12.2). */
public final class RainHandler {
    private boolean wasRaining;

    @SubscribeEvent
    public void onWorldTick(TickEvent.WorldTickEvent event) {
        if (event.phase != TickEvent.Phase.END || event.world.isRemote) {
            return;
        }
        World world = event.world;
        if (world.provider.getDimension() != 0 || !RainConfig.enabled()) {
            return;
        }
        WorldInfo info = world.getWorldInfo();
        boolean raining = info.isRaining();
        if (RainConfig.alwaysRain()) {
            if (!raining || info.getRainTime() < RainRules.ENDLESS_REFILL_BELOW) {
                info.setRaining(true);
                info.setRainTime(RainRules.ENDLESS_TICKS);
            }
            return;
        }
        if (RainConfig.neverRain()) {
            if (raining) {
                info.setRaining(false);
                info.setRainTime(1000);
            }
            return;
        }
        if (raining && !wasRaining) {
            info.setRainTime(RainRules.extendedDuration(
                    info.getRainTime(),
                    RainConfig.rainMultiplier(),
                    RainConfig.minRainTicks(),
                    RainConfig.maxRainTicks()));
        }
        wasRaining = raining;
    }
}

package itamio.rainlonger;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.fabricmc.loader.api.FabricLoader;

/** Fabric entry point. Extends, shortens or pins the rain duration. */
public class RainLongerMod implements ModInitializer {
    public static final String MODID = "rainlonger";

    @Override
    public void onInitialize() {
        RainConfig.load(FabricLoader.getInstance().getConfigDir().resolve("rainlonger.json"));
        ServerTickEvents.END_LEVEL_TICK.register(RainHandler::onWorldTick);
    }
}

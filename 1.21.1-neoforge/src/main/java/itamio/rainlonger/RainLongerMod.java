package itamio.rainlonger;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.loading.FMLPaths;
import net.neoforged.neoforge.common.NeoForge;

@Mod(RainLongerMod.MODID)
public class RainLongerMod {
    public static final String MODID = "rainlonger";

    public RainLongerMod(IEventBus modEventBus) {
        RainConfig.load(FMLPaths.CONFIGDIR.get().resolve("rainlonger.json"));
        NeoForge.EVENT_BUS.register(new RainHandler());
    }
}

package itamio.rainlonger;

import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.loading.FMLPaths;

@Mod(RainLongerMod.MODID)
public class RainLongerMod {
    public static final String MODID = "rainlonger";

    public RainLongerMod() {
        RainConfig.load(FMLPaths.CONFIGDIR.get().resolve("rainlonger.json"));
        MinecraftForge.EVENT_BUS.register(new RainHandler());
    }
}

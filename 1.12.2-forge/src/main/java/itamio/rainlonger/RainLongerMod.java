package itamio.rainlonger;

import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;

@Mod(modid = RainLongerMod.MODID, name = "Longer Rain", version = "1.0.0",
        acceptableRemoteVersions = "*")
public class RainLongerMod {
    public static final String MODID = "rainlonger";

    @Mod.EventHandler
    public void preInit(FMLPreInitializationEvent event) {
        RainConfig.load(event.getSuggestedConfigurationFile().getParentFile().toPath()
                .resolve("rainlonger.json"));
        MinecraftForge.EVENT_BUS.register(new RainHandler());
    }
}

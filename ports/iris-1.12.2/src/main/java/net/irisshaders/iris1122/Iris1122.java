package net.irisshaders.iris1122;

import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;

@Mod(modid = Iris1122.MODID, name = "Iris", version = "0.1.0", acceptedMinecraftVersions = "[1.12.2]")
public class Iris1122 {
    public static final String MODID = "iris";

    @Mod.EventHandler
    public void init(FMLInitializationEvent event) {
        System.out.println("[Iris] Forge 1.12.2 compatibility scaffold loaded.");
    }
}

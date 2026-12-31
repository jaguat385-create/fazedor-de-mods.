package net.caffeinemc.lithium1122;

import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;

@Mod(modid = Lithium1122.MODID, name = "Lithium", version = "0.1.0", acceptedMinecraftVersions = "[1.12.2]")
public class Lithium1122 {
    public static final String MODID = "lithium";

    @Mod.EventHandler
    public void init(FMLInitializationEvent event) {
        System.out.println("[Lithium] Forge 1.12.2 compatibility scaffold loaded.");
    }
}

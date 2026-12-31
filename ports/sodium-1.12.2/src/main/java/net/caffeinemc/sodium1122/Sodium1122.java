package net.caffeinemc.sodium1122;

import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;

@Mod(modid = Sodium1122.MODID, name = "Sodium", version = "0.1.0", acceptedMinecraftVersions = "[1.12.2]")
public class Sodium1122 {
    public static final String MODID = "sodium";

    @Mod.EventHandler
    public void init(FMLInitializationEvent event) {
        System.out.println("[Sodium] Forge 1.12.2 compatibility scaffold loaded.");
    }
}

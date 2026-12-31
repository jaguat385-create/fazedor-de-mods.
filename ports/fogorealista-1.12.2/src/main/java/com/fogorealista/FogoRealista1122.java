package com.fogorealista;

import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.item.Item;
import net.minecraftforge.event.RegistryEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.registry.GameRegistry.ObjectHolder;
import net.minecraftforge.fml.common.Mod.EventBusSubscriber;

@Mod(modid = FogoRealista1122.MODID, name = "Fogo Realista", version = "0.1.0", acceptedMinecraftVersions = "[1.12.2]")
@EventBusSubscriber
public class FogoRealista1122 {
    public static final String MODID = "fogorealista";

    @Mod.EventHandler
    public void preInit(FMLPreInitializationEvent event) {
        event.getModLog().info("Fogo Realista 1.12.2 bootstrap loaded.");
    }

    @SubscribeEvent
    public static void registerItems(RegistryEvent.Register<Item> event) {
        event.getRegistry().register(
            new Item()
                .setRegistryName(MODID, "gasoline_can")
                .setUnlocalizedName(MODID + ".gasoline_can")
                .setCreativeTab(CreativeTabs.MISC)
        );
        event.getRegistry().register(
            new Item()
                .setRegistryName(MODID, "lighter")
                .setUnlocalizedName(MODID + ".lighter")
                .setMaxStackSize(1)
                .setCreativeTab(CreativeTabs.TOOLS)
        );
        event.getRegistry().register(
            new Item()
                .setRegistryName(MODID, "matchbox")
                .setUnlocalizedName(MODID + ".matchbox")
                .setMaxStackSize(1)
                .setCreativeTab(CreativeTabs.MISC)
        );
    }
}

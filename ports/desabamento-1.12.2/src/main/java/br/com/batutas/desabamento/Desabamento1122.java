package br.com.batutas.desabamento;

import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.registry.GameRegistry;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import net.minecraftforge.fml.common.eventhandler.EventBus;
import net.minecraftforge.fml.common.eventhandler.EventBus;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import net.minecraftforge.fml.common.Mod.EventHandler;
import net.minecraftforge.fml.common.Mod.Instance;
import net.minecraftforge.fml.common.event.FMLServerStartingEvent;
import net.minecraftforge.fml.common.registry.GameRegistry.ObjectHolder;
import net.minecraft.creativetab.CreativeTabs;

@Mod(modid = Desabamento1122.MODID, name = "Desabamento - Batutas (Port 1.12.2)", version = "0.1.0", acceptedMinecraftVersions = "[1.12.2]")
public class Desabamento1122 {
    public static final String MODID = "desabamento1122";

    @EventHandler
    public void preInit(FMLPreInitializationEvent event) {
        // Port base: Forge 1.12.2 bootstrap. Gameplay migration is implemented in subsequent port commits.
    }

    @EventHandler
    public void init(FMLInitializationEvent event) {
    }
}

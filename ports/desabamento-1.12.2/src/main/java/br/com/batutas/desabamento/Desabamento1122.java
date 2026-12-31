package br.com.batutas.desabamento;

import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;

@Mod(modid = Desabamento1122.MODID, name = "Desabamento - Batutas (Port 1.12.2)", version = "0.1.0", acceptedMinecraftVersions = "[1.12.2]")
public class Desabamento1122 {
    public static final String MODID = "desabamento1122";

    @Mod.EventHandler
    public void preInit(FMLPreInitializationEvent event) {
        // Bootstrap de compatibilidade Forge 1.12.2.
        // A mecânica de seleção e colapso do mod original ainda não foi portada.
    }

    @Mod.EventHandler
    public void init(FMLInitializationEvent event) {
    }
}

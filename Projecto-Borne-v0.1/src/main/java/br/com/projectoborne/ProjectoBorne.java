package br.com.projectoborne;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroups;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class ProjectoBorne implements ModInitializer {
    public static final String MOD_ID = "projectoborne";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    public static final Item WEB_LAUNCHER = Registry.register(
            Registries.ITEM,
            new Identifier(MOD_ID, "web_launcher"),
            new WebLauncherItem(new Item.Settings().maxCount(1))
    );

    @Override
    public void onInitialize() {
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.TOOLS)
                .register(entries -> entries.add(WEB_LAUNCHER));

        LOGGER.info("Projecto Borne v0.1 inicializado.");
    }
}

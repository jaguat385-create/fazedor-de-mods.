package br.com.projectoborne;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroups;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.sound.SoundEvent;
import net.minecraft.util.Identifier;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class ProjectoBorne implements ModInitializer {
    public static final String MOD_ID = "projectoborne";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    public static final SoundEvent WEB_SHOOT = registerSound("spiderman_web_swing");
    public static final SoundEvent WEB_RELEASE = registerSound("spiderman_swing_release");
    public static final SoundEvent SPIDER_SENSE = registerSound("spider_sense");

    public static final Item WEB_LAUNCHER = Registry.register(
            Registries.ITEM, id("web_launcher"),
            new WebLauncherItem(new Item.Settings().maxCount(1))
    );
    public static final Item WEB_ZIP = Registry.register(
            Registries.ITEM, id("web_zip"),
            new WebZipItem(new Item.Settings().maxCount(1))
    );

    private static SoundEvent registerSound(String path) {
        Identifier soundId = new Identifier(MOD_ID, path);
        return Registry.register(Registries.SOUND_EVENT, soundId, SoundEvent.of(soundId));
    }

    public static Identifier id(String path) { return new Identifier(MOD_ID, path); }

    @Override
    public void onInitialize() {
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.TOOLS).register(entries -> {
            entries.add(WEB_LAUNCHER);
            entries.add(WEB_ZIP);
        });
        WallCrawl.register();
        LOGGER.info("Projecto Borne v0.3.0 inicializado.");
    }
}
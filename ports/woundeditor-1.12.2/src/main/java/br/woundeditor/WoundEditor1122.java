package br.woundeditor;

import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ActionResult;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.text.TextComponentString;
import net.minecraft.world.World;
import net.minecraftforge.event.RegistryEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

@Mod(modid = WoundEditor1122.MODID, name = "Wound Editor", version = "0.1.0", acceptedMinecraftVersions = "[1.12.2]")
@Mod.EventBusSubscriber
public class WoundEditor1122 {
    public static final String MODID = "woundeditor";
    public static Item SCENE_EDITOR;

    @SubscribeEvent
    public static void registerItems(RegistryEvent.Register<Item> event) {
        SCENE_EDITOR = new SceneEditor();
        event.getRegistry().register(SCENE_EDITOR);
    }

    public static class SceneEditor extends Item {
        public SceneEditor() {
            setRegistryName(new ResourceLocation(MODID, "scene_editor"));
            setCreativeTab(CreativeTabs.TOOLS);
            setMaxStackSize(1);
        }

        @Override
        public String getTranslationKey() {
            return "item.woundeditor.scene_editor";
        }

        @Override
        public ActionResult<ItemStack> onItemRightClick(World world, EntityPlayer player, EnumHand hand) {
            if (!world.isRemote) {
                player.sendMessage(new TextComponentString(
                    "Wound Editor: ferramenta de cena carregada. O editor visual ainda não foi portado."
                ));
            }
            return new ActionResult<ItemStack>(EnumActionResult.SUCCESS, player.getHeldItem(hand));
        }
    }
}

package br.woundexpansion;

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

@Mod(modid = WoundExpansion1122.MODID, name = "Wound Editor Expansion", version = "0.1.0", acceptedMinecraftVersions = "[1.12.2]")
@Mod.EventBusSubscriber
public class WoundExpansion1122 {
    public static final String MODID = "woundexpansion";
    public static Item RIG_TOOL;

    @SubscribeEvent
    public static void registerItems(RegistryEvent.Register<Item> event) {
        RIG_TOOL = new RigSceneTool();
        event.getRegistry().register(RIG_TOOL);
    }

    public static class RigSceneTool extends Item {
        public RigSceneTool() {
            setRegistryName(new ResourceLocation(MODID, "rig_scene_tool"));
            setCreativeTab(CreativeTabs.TOOLS);
            setMaxStackSize(1);
        }

        @Override
        public String getTranslationKey() {
            return "item.woundexpansion.rig_scene_tool";
        }

        @Override
        public ActionResult<ItemStack> onItemRightClick(World world, EntityPlayer player, EnumHand hand) {
            if (!world.isRemote) {
                player.sendMessage(new TextComponentString("Wound Editor Expansion: ferramenta de cena carregada. Rigging e animações originais ainda não foram portados."));
            }
            return new ActionResult<ItemStack>(EnumActionResult.SUCCESS, player.getHeldItem(hand));
        }
    }
}

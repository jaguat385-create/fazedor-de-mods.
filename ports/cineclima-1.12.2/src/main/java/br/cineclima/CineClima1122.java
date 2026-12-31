package br.cineclima;

import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ActionResult;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.util.ResourceLocation;
import net.minecraft.world.World;
import net.minecraftforge.event.RegistryEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.registry.GameRegistry;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@Mod(modid = CineClima1122.MODID, name = "CineClima Studio", version = "0.1.0", acceptedMinecraftVersions = "[1.12.2]")
@Mod.EventBusSubscriber
public class CineClima1122 {
    public static final String MODID = "cineclima";
    public static Item CLIMATE_CONTROLLER;

    @SubscribeEvent
    public static void registerItems(RegistryEvent.Register<Item> event) {
        CLIMATE_CONTROLLER = new ClimateController();
        event.getRegistry().register(CLIMATE_CONTROLLER);
    }

    public static class ClimateController extends Item {
        public ClimateController() {
            setRegistryName(new ResourceLocation(MODID, "climate_controller"));
            setCreativeTab(CreativeTabs.TOOLS);
            setMaxStackSize(1);
        }

        @Override
        public String getTranslationKey() {
            return "item.cineclima.climate_controller";
        }

        @Override
        public ActionResult<ItemStack> onItemRightClick(World world, EntityPlayer player, EnumHand hand) {
            ItemStack stack = player.getHeldItem(hand);
            if (!world.isRemote) {
                boolean rain = !world.isRaining();
                world.getWorldInfo().setRaining(rain);
                world.getWorldInfo().setThundering(false);
                world.getWorldInfo().setRainTime(rain ? 12000 : 6000);
                player.sendMessage(new net.minecraft.util.text.TextComponentString(
                    rain ? "CineClima: chuva ativada." : "CineClima: chuva desativada."
                ));
            }
            return new ActionResult<ItemStack>(EnumActionResult.SUCCESS, stack);
        }
    }
}

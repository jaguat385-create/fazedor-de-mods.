package br.com.projectoborne;

import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.sound.SoundCategory;
import net.minecraft.util.Hand;
import net.minecraft.util.TypedActionResult;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;

public final class WebZipItem extends Item {
    private static final double RANGE = 48.0;
    private static final double ZIP_SPEED = 1.35;

    public WebZipItem(Settings settings) { super(settings); }

    @Override
    public TypedActionResult<ItemStack> use(World world, PlayerEntity player, Hand hand) {
        ItemStack stack = player.getStackInHand(hand);
        HitResult hit = player.raycast(RANGE, 1.0F, false);
        if (!(hit instanceof BlockHitResult blockHit) || hit.getType() != HitResult.Type.BLOCK) {
            return TypedActionResult.fail(stack);
        }

        Vec3d destination = blockHit.getPos();
        Vec3d direction = destination.subtract(player.getPos()).normalize();
        if (!world.isClient) {
            player.setVelocity(direction.multiply(ZIP_SPEED).add(0.0, 0.12, 0.0));
            player.velocityModified = true;
            world.playSound(null, player.getBlockPos(), ProjectoBorne.WEB_SHOOT,
                    SoundCategory.PLAYERS, 0.7F, 1.15F);
        }
        return TypedActionResult.success(stack, world.isClient);
    }
}
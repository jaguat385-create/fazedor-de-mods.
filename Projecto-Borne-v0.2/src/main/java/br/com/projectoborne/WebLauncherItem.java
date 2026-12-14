package br.com.projectoborne;

import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundCategory;
import net.minecraft.util.Hand;
import net.minecraft.util.TypedActionResult;
import net.minecraft.util.UseAction;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;

public final class WebLauncherItem extends Item {
    private static final double MAX_RANGE = 28.0;
    private static final double STOP_DISTANCE = 2.2;
    private static final double PULL_ACCELERATION = 0.075;
    private static final int PARTICLE_POINTS = 10;

    public WebLauncherItem(Settings settings) { super(settings); }

    @Override
    public TypedActionResult<ItemStack> use(World world, PlayerEntity user, Hand hand) {
        ItemStack stack = user.getStackInHand(hand);
        if (user.isSneaking()) {
            if (!world.isClient) SpiderSense.scan(world, user);
            return TypedActionResult.success(stack, world.isClient);
        }
        user.setCurrentHand(hand);
        if (!world.isClient) {
            world.playSound(null, user.getBlockPos(), ProjectoBorne.WEB_SHOOT,
                    SoundCategory.PLAYERS, 0.75F, 1.0F);
        }
        return TypedActionResult.consume(stack);
    }

    @Override public int getMaxUseTime(ItemStack stack) { return 72000; }
    @Override public UseAction getUseAction(ItemStack stack) { return UseAction.BOW; }

    @Override
    public void usageTick(World world, LivingEntity user, ItemStack stack, int remainingUseTicks) {
        if (world.isClient || !(user instanceof PlayerEntity player)) return;
        HitResult hit = player.raycast(MAX_RANGE, 1.0F, false);
        if (!(hit instanceof BlockHitResult blockHit) || hit.getType() != HitResult.Type.BLOCK) return;

        Vec3d anchor = Vec3d.ofCenter(blockHit.getBlockPos());
        Vec3d handPosition = player.getPos().add(0.0, player.getHeight() * 0.72, 0.0);
        Vec3d offset = anchor.subtract(player.getPos());
        double distance = offset.length();
        if (distance <= STOP_DISTANCE || distance < 0.001) return;

        Vec3d direction = offset.normalize();
        player.addVelocity(direction.x * PULL_ACCELERATION,
                direction.y * PULL_ACCELERATION, direction.z * PULL_ACCELERATION);
        player.velocityModified = true;

        if (world instanceof ServerWorld serverWorld && remainingUseTicks % 2 == 0) {
            Vec3d line = anchor.subtract(handPosition);
            for (int i = 0; i <= PARTICLE_POINTS; i++) {
                Vec3d point = handPosition.add(line.multiply(i / (double) PARTICLE_POINTS));
                serverWorld.spawnParticles(ParticleTypes.CLOUD, point.x, point.y, point.z,
                        1, 0.006, 0.006, 0.006, 0.0);
            }
        }
    }

    @Override
    public void onStoppedUsing(ItemStack stack, World world, LivingEntity user, int remainingUseTicks) {
        if (!world.isClient && user instanceof PlayerEntity player && remainingUseTicks < getMaxUseTime(stack)) {
            world.playSound(null, player.getBlockPos(), ProjectoBorne.WEB_RELEASE,
                    SoundCategory.PLAYERS, 0.65F, 1.0F);
        }
    }
}

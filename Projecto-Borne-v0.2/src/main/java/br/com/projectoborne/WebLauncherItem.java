package br.com.projectoborne;

import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.sound.SoundCategory;
import net.minecraft.util.Hand;
import net.minecraft.util.TypedActionResult;
import net.minecraft.util.UseAction;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;

public final class WebLauncherItem extends Item {
    public static final String ANCHOR_X = "ProjectoBorneAnchorX";
    public static final String ANCHOR_Y = "ProjectoBorneAnchorY";
    public static final String ANCHOR_Z = "ProjectoBorneAnchorZ";
    public static final String ROPE_LENGTH = "ProjectoBorneRopeLength";
    private static final double MAX_RANGE = 48.0;
    private static final double MIN_ROPE = 3.0;
    private static final double MAX_ROPE = 48.0;
    private static final double SWING_ACCELERATION = 0.018;

    public WebLauncherItem(Settings settings) { super(settings); }

    @Override
    public TypedActionResult<ItemStack> use(World world, PlayerEntity user, Hand hand) {
        ItemStack stack = user.getStackInHand(hand);
        if (user.isSneaking()) {
            if (!world.isClient) SpiderSense.scan(world, user);
            return TypedActionResult.success(stack, world.isClient);
        }

        HitResult hit = user.raycast(MAX_RANGE, 1.0F, false);
        if (hit instanceof BlockHitResult blockHit && hit.getType() == HitResult.Type.BLOCK) {
            Vec3d anchor = blockHit.getPos();
            double length = Math.max(MIN_ROPE, Math.min(MAX_ROPE, user.getPos().distanceTo(anchor)));
            stack.getOrCreateNbt().putDouble(ANCHOR_X, anchor.x);
            stack.getOrCreateNbt().putDouble(ANCHOR_Y, anchor.y);
            stack.getOrCreateNbt().putDouble(ANCHOR_Z, anchor.z);
            stack.getOrCreateNbt().putDouble(ROPE_LENGTH, length);
        } else {
            stack.getOrCreateNbt().remove(ANCHOR_X);
            stack.getOrCreateNbt().remove(ANCHOR_Y);
            stack.getOrCreateNbt().remove(ANCHOR_Z);
            stack.getOrCreateNbt().remove(ROPE_LENGTH);
        }

        user.setCurrentHand(hand);
        if (!world.isClient) {
            world.playSound(null, user.getBlockPos(), ProjectoBorne.WEB_SHOOT,
                    SoundCategory.PLAYERS, 0.8F, 1.0F);
        }
        return TypedActionResult.consume(stack);
    }

    @Override public int getMaxUseTime(ItemStack stack) { return 72000; }
    @Override public UseAction getUseAction(ItemStack stack) { return UseAction.BOW; }

    @Override
    public void usageTick(World world, LivingEntity user, ItemStack stack, int remainingUseTicks) {
        if (world.isClient || !(user instanceof PlayerEntity player)) return;
        if (!stack.hasNbt() || !stack.getNbt().contains(ANCHOR_X)) return;

        var nbt = stack.getNbt();
        Vec3d anchor = new Vec3d(nbt.getDouble(ANCHOR_X), nbt.getDouble(ANCHOR_Y),
                nbt.getDouble(ANCHOR_Z));
        double ropeLength = nbt.getDouble(ROPE_LENGTH);
        Vec3d fromAnchor = player.getPos().subtract(anchor);
        double distance = fromAnchor.length();
        if (distance < 0.001 || distance <= ropeLength) {
            applySwingSteering(player, anchor);
            return;
        }

        Vec3d radial = fromAnchor.normalize();
        Vec3d correctedPosition = anchor.add(radial.multiply(ropeLength));
        player.setPosition(correctedPosition.x, correctedPosition.y, correctedPosition.z);

        Vec3d velocity = player.getVelocity();
        double outwardSpeed = velocity.dotProduct(radial);
        if (outwardSpeed > 0.0) velocity = velocity.subtract(radial.multiply(outwardSpeed));
        player.setVelocity(velocity);
        player.velocityModified = true;
        applySwingSteering(player, anchor);
    }

    private static void applySwingSteering(PlayerEntity player, Vec3d anchor) {
        Vec3d towardAnchor = anchor.subtract(player.getPos()).normalize();
        Vec3d look = player.getRotationVec(1.0F);
        Vec3d tangent = look.subtract(towardAnchor.multiply(look.dotProduct(towardAnchor)));
        if (tangent.lengthSquared() > 0.0001) {
            tangent = tangent.normalize();
            player.addVelocity(tangent.x * SWING_ACCELERATION,
                    tangent.y * SWING_ACCELERATION, tangent.z * SWING_ACCELERATION);
            player.velocityModified = true;
        }
    }

    @Override
    public void onStoppedUsing(ItemStack stack, World world, LivingEntity user, int remainingUseTicks) {
        if (!world.isClient && user instanceof PlayerEntity player
                && remainingUseTicks < getMaxUseTime(stack)) {
            world.playSound(null, player.getBlockPos(), ProjectoBorne.WEB_RELEASE,
                    SoundCategory.PLAYERS, 0.7F, 1.0F);
        }
    }
}
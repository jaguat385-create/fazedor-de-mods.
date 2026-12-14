package br.com.projectoborne;

import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.mob.HostileEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.sound.SoundCategory;
import net.minecraft.util.math.Box;
import net.minecraft.world.World;

public final class SpiderSense {
    private SpiderSense() {}

    public static void scan(World world, PlayerEntity player) {
        Box area = player.getBoundingBox().expand(12.0);
        var nearby = world.getEntitiesByClass(LivingEntity.class, area,
                entity -> entity.isAlive() && entity instanceof HostileEntity);

        world.playSound(null, player.getBlockPos(), ProjectoBorne.SPIDER_SENSE,
                SoundCategory.PLAYERS, 0.8F, 1.0F);
        for (LivingEntity entity : nearby) {
            entity.addStatusEffect(new StatusEffectInstance(
                    StatusEffects.GLOWING, 60, 0, false, false, false));
        }
    }
}
package br.com.projectoborne;

import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.mob.HostileEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundCategory;
import net.minecraft.util.math.Box;
import net.minecraft.world.World;

public final class SpiderSense {
    private SpiderSense() {}

    public static void scan(World world, PlayerEntity player) {
        if (!(world instanceof ServerWorld serverWorld)) return;
        Box area = player.getBoundingBox().expand(12.0);
        var nearby = world.getEntitiesByClass(LivingEntity.class, area,
                entity -> entity.isAlive() && entity instanceof HostileEntity);

        world.playSound(null, player.getBlockPos(), ProjectoBorne.SPIDER_SENSE,
                SoundCategory.PLAYERS, 0.8F, 1.0F);
        for (LivingEntity entity : nearby) {
            serverWorld.spawnParticles(ParticleTypes.END_ROD,
                    entity.getX(), entity.getBodyY(0.5), entity.getZ(),
                    5, 0.25, 0.35, 0.25, 0.01);
        }
        serverWorld.spawnParticles(ParticleTypes.CRIT,
                player.getX(), player.getBodyY(0.75), player.getZ(),
                12, 0.45, 0.35, 0.45, 0.02);
    }
}

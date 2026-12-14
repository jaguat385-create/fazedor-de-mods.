package br.com.projectoborne;

import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.math.Vec3d;

public final class WallCrawl {
    private WallCrawl() {}

    public static void register() {
        ServerTickEvents.END_WORLD_TICK.register(world -> {
            for (PlayerEntity player : world.getPlayers()) {
                boolean equipped = player.getMainHandStack().isOf(ProjectoBorne.WEB_LAUNCHER)
                        || player.getOffHandStack().isOf(ProjectoBorne.WEB_LAUNCHER);
                boolean clinging = equipped && player.isSneaking() && player.horizontalCollision
                        && !player.isOnGround();

                if (clinging) {
                    player.setNoGravity(true);
                    Vec3d velocity = player.getVelocity();
                    double climb = 0.0;
                    if (player.getPitch() < -18.0F) climb = 0.11;
                    else if (player.getPitch() > 28.0F) climb = -0.08;
                    player.setVelocity(velocity.x * 0.75, climb, velocity.z * 0.75);
                    player.velocityModified = true;
                } else if (player.hasNoGravity()) {
                    player.setNoGravity(false);
                }
            }
        });
    }
}
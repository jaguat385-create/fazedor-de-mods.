package br.com.projectoborne;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.WorldRenderContext;
import net.fabricmc.fabric.api.client.rendering.v1.WorldRenderEvents;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.item.ItemStack;
import net.minecraft.util.math.Vec3d;
import org.joml.Matrix4f;

public final class ProjectoBorneClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        WorldRenderEvents.AFTER_ENTITIES.register(ProjectoBorneClient::renderWebLine);
    }

    private static void renderWebLine(WorldRenderContext context) {
        MinecraftClient client = MinecraftClient.getInstance();
        if (client.player == null || client.world == null || !client.player.isUsingItem()) return;

        ItemStack active = client.player.getActiveItem();
        if (!active.isOf(ProjectoBorne.WEB_LAUNCHER) || !active.hasNbt()
                || !active.getNbt().contains(WebLauncherItem.ANCHOR_X)) return;

        var nbt = active.getNbt();
        Vec3d anchor = new Vec3d(nbt.getDouble(WebLauncherItem.ANCHOR_X),
                nbt.getDouble(WebLauncherItem.ANCHOR_Y),
                nbt.getDouble(WebLauncherItem.ANCHOR_Z));
        Vec3d hand = client.player.getCameraPosVec(context.tickDelta())
                .add(client.player.getRotationVec(context.tickDelta()).multiply(0.22));
        Vec3d camera = context.camera().getPos();

        var matrices = context.matrixStack();
        if (matrices == null || context.consumers() == null) return;
        matrices.push();
        matrices.translate(-camera.x, -camera.y, -camera.z);
        Matrix4f matrix = matrices.peek().getPositionMatrix();
        VertexConsumer vertex = context.consumers().getBuffer(RenderLayer.getLines());

        Vec3d direction = anchor.subtract(hand).normalize();
        vertex.vertex(matrix, (float) hand.x, (float) hand.y, (float) hand.z)
                .color(245, 245, 255, 255)
                .normal((float) direction.x, (float) direction.y, (float) direction.z).next();
        vertex.vertex(matrix, (float) anchor.x, (float) anchor.y, (float) anchor.z)
                .color(245, 245, 255, 255)
                .normal((float) direction.x, (float) direction.y, (float) direction.z).next();
        matrices.pop();
    }
}
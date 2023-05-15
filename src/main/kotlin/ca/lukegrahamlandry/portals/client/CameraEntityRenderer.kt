package ca.lukegrahamlandry.portals.client

import ca.lukegrahamlandry.portals.common.game.CameraEntity
import com.mojang.blaze3d.vertex.PoseStack
import net.minecraft.client.renderer.MultiBufferSource
import net.minecraft.client.renderer.entity.EntityRenderer
import net.minecraft.client.renderer.entity.EntityRendererProvider.Context
import net.minecraft.client.renderer.texture.MissingTextureAtlasSprite
import net.minecraft.resources.ResourceLocation

class CameraEntityRenderer(ctx: Context) : EntityRenderer<CameraEntity>(ctx) {
    override fun render(
        pEntity: CameraEntity,
        pEntityYaw: Float,
        pPartialTick: Float,
        pPoseStack: PoseStack,
        pBuffer: MultiBufferSource,
        pPackedLight: Int
    ) {

    }

    override fun getTextureLocation(self: CameraEntity): ResourceLocation = MissingTextureAtlasSprite.getLocation()
}
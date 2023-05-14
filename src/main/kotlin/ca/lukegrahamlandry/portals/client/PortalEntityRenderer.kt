package ca.lukegrahamlandry.portals.client

import ca.lukegrahamlandry.portals.client.ClientEvents.TEXTURE
import ca.lukegrahamlandry.portals.common.ModMain
import ca.lukegrahamlandry.portals.common.game.PortalEntity
import com.mojang.blaze3d.vertex.PoseStack
import com.mojang.blaze3d.vertex.VertexConsumer
import com.mojang.math.Matrix3f
import com.mojang.math.Matrix4f
import net.minecraft.client.Minecraft
import net.minecraft.client.renderer.LevelRenderer
import net.minecraft.client.renderer.MultiBufferSource
import net.minecraft.client.renderer.RenderType
import net.minecraft.client.renderer.entity.EntityRenderer
import net.minecraft.client.renderer.entity.EntityRendererProvider.Context
import net.minecraft.client.renderer.texture.OverlayTexture
import net.minecraft.core.BlockPos
import net.minecraft.core.Direction
import net.minecraft.resources.ResourceLocation
import net.minecraft.util.Mth
import net.minecraft.world.entity.Entity

class PortalEntityRenderer(ctx: Context): EntityRenderer<PortalEntity>(ctx) {
//    var STATE_SHARD = RenderStateShard.EmptyTextureStateShard(
//        {
//            // setup
//            TEXTURE!!.downloadTexture()
//            RenderSystem.bindTexture(TEXTURE!!.colorTextureId)
//    }, {
//            // cleanup
//            TEXTURE!!.unbindRead()
//    })
//
//    val COMP_STATE =  CompositeState.builder().setTextureState(STATE_SHARD).setShaderState(
//        ShaderStateShard { GameRenderer.getRendertypeEntitySolidShader() }).createCompositeState(false);
//    private val RENDER_TYPE = RenderType.create("portal", DefaultVertexFormat.NEW_ENTITY, VertexFormat.Mode.QUADS, 256, false, false, COMP_STATE)

    override fun render(
        pEntity: PortalEntity,
        pEntityYaw: Float,
        pPartialTick: Float,
        pPoseStack: PoseStack,
        pBuffer: MultiBufferSource,
        pPackedLight: Int
    ) {
        ClientEvents.PORTALS[pEntity.uuid] = pEntity

        if (TEXTURE != null && !ClientEvents.DOING_PORTAL) {
            val rl = ResourceLocation(ModMain.MOD_ID, "tempportaltexture")
            Minecraft.getInstance().textureManager.register(rl, TEXTURE!!)
            val vertexconsumer = pBuffer.getBuffer(RenderType.entityCutout(rl))
            renderPainting(pPoseStack, vertexconsumer, pEntity, 100, 100)
        }
    }



    // TODO: remove

    fun renderPainting(
        pPoseStack: PoseStack,
        p_115560_: VertexConsumer,
        pPainting: Entity,
        p_115562_: Int,
        p_115563_: Int
    ) {
        val `posestack$pose` = pPoseStack.last()
        val matrix4f = `posestack$pose`.pose()
        val matrix3f = `posestack$pose`.normal()
        val f = (-p_115562_).toFloat() / 2.0f
        val f1 = (-p_115563_).toFloat() / 2.0f
        val f2 = 0.5f
        val f3 = 0.0F
        val f4 = 100.0F
        val f5 = 0.0F
        val f6 = 100.0F
        val f7 = 0.0F
        val f8 = 100.0F
        val f9 = 0.0F
        val f10 = 100.0F
        val f11 = 0.0F
        val f12 = 100.0F
        val f13 = 0.0F
        val f14 = 100.0F
        val i = p_115562_ / 16
        val j = p_115563_ / 16
        val d0 = 16.0 / i.toDouble()
        val d1 = 16.0 / j.toDouble()
        for (k in 0 until i) {
            for (l in 0 until j) {
                val f15 = f + ((k + 1) * 16).toFloat()
                val f16 = f + (k * 16).toFloat()
                val f17 = f1 + ((l + 1) * 16).toFloat()
                val f18 = f1 + (l * 16).toFloat()
                var i1 = pPainting.blockX
                val j1 = Mth.floor(pPainting.y + ((f17 + f18) / 2.0f / 16.0f).toDouble())
                var k1 = pPainting.blockZ
                val direction = Direction.NORTH
                if (direction == Direction.NORTH) {
                    i1 = Mth.floor(pPainting.x + ((f15 + f16) / 2.0f / 16.0f).toDouble())
                }
                if (direction == Direction.WEST) {
                    k1 = Mth.floor(pPainting.z - ((f15 + f16) / 2.0f / 16.0f).toDouble())
                }
                if (direction == Direction.SOUTH) {
                    i1 = Mth.floor(pPainting.x - ((f15 + f16) / 2.0f / 16.0f).toDouble())
                }
                if (direction == Direction.EAST) {
                    k1 = Mth.floor(pPainting.z + ((f15 + f16) / 2.0f / 16.0f).toDouble())
                }
                val l1 = LevelRenderer.getLightColor(pPainting.level, BlockPos(i1, j1, k1))
                val f19 = 0.0F
                val f20 = 100.0F
                val f21 = 0.0F
                val f22 = 100.0F
                vertex(matrix4f, matrix3f, p_115560_, f15, f18, f20, f21, -0.5f, 0, 0, -1, l1)
                vertex(matrix4f, matrix3f, p_115560_, f16, f18, f19, f21, -0.5f, 0, 0, -1, l1)
                vertex(matrix4f, matrix3f, p_115560_, f16, f17, f19, f22, -0.5f, 0, 0, -1, l1)
                vertex(matrix4f, matrix3f, p_115560_, f15, f17, f20, f22, -0.5f, 0, 0, -1, l1)
                vertex(matrix4f, matrix3f, p_115560_, f15, f17, f4, f5, 0.5f, 0, 0, 1, l1)
                vertex(matrix4f, matrix3f, p_115560_, f16, f17, f3, f5, 0.5f, 0, 0, 1, l1)
                vertex(matrix4f, matrix3f, p_115560_, f16, f18, f3, f6, 0.5f, 0, 0, 1, l1)
                vertex(matrix4f, matrix3f, p_115560_, f15, f18, f4, f6, 0.5f, 0, 0, 1, l1)
                vertex(matrix4f, matrix3f, p_115560_, f15, f17, f7, f9, -0.5f, 0, 1, 0, l1)
                vertex(matrix4f, matrix3f, p_115560_, f16, f17, f8, f9, -0.5f, 0, 1, 0, l1)
                vertex(matrix4f, matrix3f, p_115560_, f16, f17, f8, f10, 0.5f, 0, 1, 0, l1)
                vertex(matrix4f, matrix3f, p_115560_, f15, f17, f7, f10, 0.5f, 0, 1, 0, l1)
                vertex(matrix4f, matrix3f, p_115560_, f15, f18, f7, f9, 0.5f, 0, -1, 0, l1)
                vertex(matrix4f, matrix3f, p_115560_, f16, f18, f8, f9, 0.5f, 0, -1, 0, l1)
                vertex(matrix4f, matrix3f, p_115560_, f16, f18, f8, f10, -0.5f, 0, -1, 0, l1)
                vertex(matrix4f, matrix3f, p_115560_, f15, f18, f7, f10, -0.5f, 0, -1, 0, l1)
                vertex(matrix4f, matrix3f, p_115560_, f15, f17, f12, f13, 0.5f, -1, 0, 0, l1)
                vertex(matrix4f, matrix3f, p_115560_, f15, f18, f12, f14, 0.5f, -1, 0, 0, l1)
                vertex(matrix4f, matrix3f, p_115560_, f15, f18, f11, f14, -0.5f, -1, 0, 0, l1)
                vertex(matrix4f, matrix3f, p_115560_, f15, f17, f11, f13, -0.5f, -1, 0, 0, l1)
                vertex(matrix4f, matrix3f, p_115560_, f16, f17, f12, f13, -0.5f, 1, 0, 0, l1)
                vertex(matrix4f, matrix3f, p_115560_, f16, f18, f12, f14, -0.5f, 1, 0, 0, l1)
                vertex(matrix4f, matrix3f, p_115560_, f16, f18, f11, f14, 0.5f, 1, 0, 0, l1)
                vertex(matrix4f, matrix3f, p_115560_, f16, f17, f11, f13, 0.5f, 1, 0, 0, l1)
            }
        }
    }

    private fun vertex(
        p_115537_: Matrix4f,
        p_115538_: Matrix3f,
        p_115539_: VertexConsumer,
        p_115540_: Float,
        p_115541_: Float,
        p_115542_: Float,
        p_115543_: Float,
        p_115544_: Float,
        p_115545_: Int,
        p_115546_: Int,
        p_115547_: Int,
        p_115548_: Int
    ) {
        p_115539_.vertex(p_115537_, p_115540_, p_115541_, p_115544_).color(255, 255, 255, 255).uv(p_115542_, p_115543_)
            .overlayCoords(OverlayTexture.NO_OVERLAY).uv2(p_115548_)
            .normal(p_115538_, p_115545_.toFloat(), p_115546_.toFloat(), p_115547_.toFloat()).endVertex()
    }

    override fun getTextureLocation(self: PortalEntity): ResourceLocation = ResourceLocation("textures/entity/zombie/zombie.png")
}
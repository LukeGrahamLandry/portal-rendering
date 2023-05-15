package ca.lukegrahamlandry.portals.client

import ca.lukegrahamlandry.portals.common.game.CameraEntity
import ca.lukegrahamlandry.portals.common.game.PortalEntity
import com.mojang.blaze3d.pipeline.TextureTarget
import com.mojang.blaze3d.platform.NativeImage
import com.mojang.blaze3d.systems.RenderSystem
import com.mojang.blaze3d.vertex.PoseStack
import net.minecraft.Util
import net.minecraft.client.Minecraft
import net.minecraft.client.Minecraft.ON_OSX
import net.minecraft.client.renderer.texture.DynamicTexture
import net.minecraftforge.event.TickEvent
import java.util.*


object ClientEvents {
    var DOING_PORTAL = false
    var PORTALS = HashMap<UUID, PortalData>()
    var TEXTURE: DynamicTexture? = null

    fun onRenderTick(event: TickEvent.RenderTickEvent) {
        val minecraft = Minecraft.getInstance()
        if (DOING_PORTAL || event.phase != TickEvent.Phase.END || minecraft.player == null || minecraft.gameMode == null) return
        DOING_PORTAL = true

        for (portal in PORTALS.values) {
            renderPortal(portal, event.renderTickTime)
        }

        DOING_PORTAL = false
    }

    private fun renderPortal(portal: PortalEntity, renderTickTime: Float) {
        val minecraft = Minecraft.getInstance()
        val portalFrame = TextureTarget(minecraft.window.width, minecraft.window.height, true, ON_OSX)

        // without changing the variable (just using bindWrite below), the world draws on the new texture but
        // clouds and stuff draws on the old texture, so it overlays the normal frame horribly.
        val normal = minecraft.mainRenderTarget;
        minecraft.mainRenderTarget = portalFrame;
        val prevCamera = minecraft.cameraEntity;
        val fakeCamera = CameraEntity()
        fakeCamera.setPos(portal.x, portal.y, portal.z)
        minecraft.level!!.addFreshEntity(fakeCamera)

        portalFrame.bindWrite(false)
        RenderSystem.viewport(0, 0, minecraft.window.width, minecraft.window.height)
        minecraft.gameRenderer.renderLevel(renderTickTime, Util.getNanos(), PoseStack())
        // minecraft.levelRenderer.doEntityOutline()
        portalFrame.unbindWrite()
        minecraft.mainRenderTarget = normal;
        minecraft.mainRenderTarget.bindWrite(true)

        val nativeimage = NativeImage(portalFrame.width, portalFrame.height, false)
        RenderSystem.bindTexture(portalFrame.colorTextureId)
        nativeimage.downloadTexture(0, true)
        // portalFrame.blitToScreen(minecraft.window.width / 10, minecraft.window.height / 10, false)
        TEXTURE = DynamicTexture(nativeimage)
        portalFrame.destroyBuffers()

        minecraft.cameraEntity = prevCamera
        fakeCamera.discard()
    }

    class PortalData(val portal: PortalEntity, val texture: DynamicTexture)
}
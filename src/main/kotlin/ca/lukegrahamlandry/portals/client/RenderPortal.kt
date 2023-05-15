package ca.lukegrahamlandry.portals.client

import ca.lukegrahamlandry.portals.ModMain
import ca.lukegrahamlandry.portals.common.game.PortalEntity
import ca.lukegrahamlandry.portals.mixins.GameRendererMixin
import com.mojang.blaze3d.pipeline.TextureTarget
import com.mojang.blaze3d.platform.NativeImage
import com.mojang.blaze3d.systems.RenderSystem
import com.mojang.blaze3d.vertex.PoseStack
import net.minecraft.Util
import net.minecraft.client.Minecraft
import net.minecraft.client.renderer.RenderType
import net.minecraft.client.renderer.texture.DynamicTexture
import net.minecraft.client.renderer.texture.MissingTextureAtlasSprite
import net.minecraft.resources.ResourceLocation
import java.util.*
import java.util.concurrent.ConcurrentHashMap

// TODO: make sure the other side is loaded on this client
class RenderPortal(private val portal: PortalEntity, private var shouldRender: Boolean) {
    private val textureLocation: ResourceLocation =
        ResourceLocation(ModMain.MOD_ID, "portal_" + portal.stringUUID.replace(oldChar = '-', newChar = '_'))
    private var hasTexture = false

    constructor(portal: PortalEntity) : this(portal, true)

    companion object {
        private var DOING_PORTAL = false
        var PORTALS = ConcurrentHashMap<UUID, RenderPortal>()

        @JvmStatic
        fun updateAllPortals() {
            val minecraft = Minecraft.getInstance()
            // Closing world crashed without the extra gameMode check
            if (DOING_PORTAL || minecraft.player == null || minecraft.gameMode == null) return
            DOING_PORTAL = true

            for (portal in PORTALS.values) {
                portal.updateTexture(minecraft.partialTick)
            }

            DOING_PORTAL = false
        }
    }

    val renderType: RenderType
        get() = if (this.hasTexture) {
            RenderType.entitySolid(this.textureLocation)
        } else {
            RenderType.entitySolid(MissingTextureAtlasSprite.getLocation())
        }

    // TODO: i feel like theres an extra round trip to the gpu which should be avoided
    // Updates this portal's texture by rendering through its connected portal's camera.
    // Does nothing if there is no connected portal OR this portal was not in view last frame.
    private fun updateTexture(renderTickTime: Float) {
        if (!this.shouldRender || this.portal.connected?.camera == null) return
        val minecraft = Minecraft.getInstance()

        val prevCamera = minecraft.cameraEntity
        minecraft.cameraEntity = this.portal.connected?.camera ?: return
        minecraft.gameRenderer.mainCamera.reset()

        val portalFrame = TextureTarget(minecraft.window.width, minecraft.window.height, true, Minecraft.ON_OSX)

        // without changing the variable (just using bindWrite below), the world draws on the new texture but
        // clouds and stuff draws on the old texture, so it overlays the normal frame horribly.
        val normal = minecraft.mainRenderTarget
        minecraft.mainRenderTarget = portalFrame

        // TODO: try keeping the camera entity in the world the whole time

        portalFrame.bindWrite(false)
        RenderSystem.viewport(0, 0, minecraft.window.width, minecraft.window.height)
        val tempRenderHand = (minecraft.gameRenderer as GameRendererMixin).renderHand
        minecraft.gameRenderer.setRenderHand(false)
        minecraft.gameRenderer.renderLevel(renderTickTime, Util.getNanos(), PoseStack())
        portalFrame.unbindWrite()
        minecraft.mainRenderTarget = normal
        minecraft.mainRenderTarget.bindWrite(true)

        val nativeImage = NativeImage(portalFrame.width, portalFrame.height, false)
        RenderSystem.bindTexture(portalFrame.colorTextureId)
        nativeImage.downloadTexture(0, true)
        val texture = DynamicTexture(nativeImage)

        // The textureManager handles closing the old texture when you replace it.
        Minecraft.getInstance().textureManager.register(this.textureLocation, texture)
        this.hasTexture = true
        portalFrame.destroyBuffers()

        minecraft.cameraEntity = prevCamera
        minecraft.gameRenderer.setRenderHand(tempRenderHand)
        minecraft.gameRenderer.mainCamera.reset()
        this.shouldRender = false
    }

    fun wasRendered() {
        this.shouldRender = true
    }
}

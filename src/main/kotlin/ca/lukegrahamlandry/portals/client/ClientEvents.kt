package ca.lukegrahamlandry.portals.client

import ca.lukegrahamlandry.portals.common.ModMain
import ca.lukegrahamlandry.portals.common.game.PortalEntity
import com.mojang.blaze3d.pipeline.TextureTarget
import com.mojang.blaze3d.platform.NativeImage
import com.mojang.blaze3d.systems.RenderSystem
import com.mojang.blaze3d.vertex.PoseStack
import net.minecraft.Util
import net.minecraft.client.Minecraft
import net.minecraft.client.Minecraft.ON_OSX
import net.minecraft.client.renderer.texture.DynamicTexture
import net.minecraftforge.api.distmarker.Dist
import net.minecraftforge.event.TickEvent
import net.minecraftforge.eventbus.api.SubscribeEvent
import net.minecraftforge.fml.common.Mod
import java.util.*


@Mod.EventBusSubscriber(modid = ModMain.MOD_ID, bus = Mod.EventBusSubscriber.Bus.FORGE, value=[Dist.CLIENT])
object ClientEvents {
    var DOING_PORTAL = false
    var PORTALS = HashMap<UUID, PortalEntity>()
    var TEXTURE: DynamicTexture? = null

    @SubscribeEvent
    fun onClientSetup(event: TickEvent.RenderTickEvent) {
        val minecraft = Minecraft.getInstance()
        if (DOING_PORTAL || event.phase != TickEvent.Phase.END || minecraft.player == null || minecraft.gameMode == null) return
        DOING_PORTAL = true

        val portalFrame = TextureTarget(minecraft.window.width / 10, minecraft.window.height / 10, true, ON_OSX)

        portalFrame.bindWrite(false)
        RenderSystem.viewport(10, 10, minecraft.window.width / 10, minecraft.window.height / 10)
        minecraft.gameRenderer.renderLevel(event.renderTickTime, Util.getNanos(), PoseStack())
        // minecraft.levelRenderer.doEntityOutline()
        portalFrame.unbindWrite()
        minecraft.mainRenderTarget.bindWrite(true)

        val nativeimage = NativeImage(portalFrame.width, portalFrame.height, false)
        RenderSystem.bindTexture(portalFrame.colorTextureId)
        nativeimage.downloadTexture(0, true)
        // portalFrame.blitToScreen(minecraft.window.width / 10, minecraft.window.height / 10, false)


        TEXTURE = DynamicTexture(nativeimage)
        DOING_PORTAL = false
    }
}
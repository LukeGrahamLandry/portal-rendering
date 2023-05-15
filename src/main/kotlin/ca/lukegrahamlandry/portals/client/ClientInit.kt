package ca.lukegrahamlandry.portals.client

import ca.lukegrahamlandry.portals.common.ModRegistries
import net.minecraftforge.client.event.EntityRenderersEvent.RegisterRenderers
import net.minecraftforge.common.MinecraftForge
import net.minecraftforge.event.TickEvent.RenderTickEvent
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext


object ClientInit {
    private fun registerRenderers(event: RegisterRenderers) {
        event.registerEntityRenderer(ModRegistries.PORTAL_ENTITY.get(), ::PortalEntityRenderer)
        event.registerEntityRenderer(ModRegistries.CAMERA_ENTITY.get(), ::CameraEntityRenderer)
    }

    @JvmStatic
    fun registerEvents() {
        MinecraftForge.EVENT_BUS.addListener { obj: RenderTickEvent -> ClientEvents.onRenderTick(obj) }
        FMLJavaModLoadingContext.get().modEventBus.addListener { obj: RegisterRenderers -> registerRenderers(obj) }
    }
}
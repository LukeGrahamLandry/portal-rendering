package ca.lukegrahamlandry.portals.client

import ca.lukegrahamlandry.portals.common.ModMain
import ca.lukegrahamlandry.portals.common.ModRegistries
import net.minecraftforge.api.distmarker.Dist
import net.minecraftforge.client.event.EntityRenderersEvent.RegisterRenderers
import net.minecraftforge.eventbus.api.SubscribeEvent
import net.minecraftforge.fml.common.Mod
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent


@Mod.EventBusSubscriber(modid = ModMain.MOD_ID, bus = Mod.EventBusSubscriber.Bus.MOD, value=[Dist.CLIENT])
object ClientInit {
    @SubscribeEvent
    fun onClientSetup(event: FMLClientSetupEvent) {

    }

    @SubscribeEvent
    fun registerRenderers(event: RegisterRenderers) {
        event.registerEntityRenderer(ModRegistries.PORTAL_ENTITY.get(), ::PortalEntityRenderer)
    }
}
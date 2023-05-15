package ca.lukegrahamlandry.portals.client

import net.minecraftforge.event.TickEvent

object ClientEvents {
    fun onRenderTick(event: TickEvent.RenderTickEvent) {
        // Since it happens at the end, portals show the world as it was last frame.
        // But I'm leaking some state that messes up the normal rendering if I do it at the beginning.
        if (event.phase == TickEvent.Phase.END) RenderPortal.updateAllPortals(event.renderTickTime)
    }
}

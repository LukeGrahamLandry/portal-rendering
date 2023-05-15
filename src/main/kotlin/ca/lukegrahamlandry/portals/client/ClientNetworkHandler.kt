package ca.lukegrahamlandry.portals.client

import ca.lukegrahamlandry.portals.common.UpdatePortalMsg
import ca.lukegrahamlandry.portals.common.game.PortalEntity
import net.minecraft.client.Minecraft

fun handlePacket(msg: UpdatePortalMsg) {
    val portal = Minecraft.getInstance().level?.getEntity(msg.networkId) ?: return
    if (portal !is PortalEntity) return
    portal.handleMsg(msg)
}

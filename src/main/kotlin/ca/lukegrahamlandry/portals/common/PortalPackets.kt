package ca.lukegrahamlandry.portals.common

import ca.lukegrahamlandry.lib.network.ClientSideHandler
import ca.lukegrahamlandry.portals.client.handlePacket
import ca.lukegrahamlandry.portals.common.game.PortalEntity

data class UpdatePortalMsg(val networkId: Int, val data: PortalEntity.Data, val cameraNetworkId: Int) :
    ClientSideHandler {
    override fun handle() {
        handlePacket(this)
    }
}

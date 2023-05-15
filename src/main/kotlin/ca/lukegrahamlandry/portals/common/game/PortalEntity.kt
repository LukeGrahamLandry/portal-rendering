package ca.lukegrahamlandry.portals.common.game

import ca.lukegrahamlandry.lib.base.json.JsonHelper
import ca.lukegrahamlandry.lib.data.DataWrapper
import ca.lukegrahamlandry.lib.data.impl.GlobalDataWrapper
import ca.lukegrahamlandry.portals.common.Location
import ca.lukegrahamlandry.portals.common.ModRegistries
import ca.lukegrahamlandry.portals.common.UpdatePortalMsg
import ca.lukegrahamlandry.portals.common.location
import net.minecraft.nbt.CompoundTag
import net.minecraft.network.chat.Component
import net.minecraft.network.protocol.Packet
import net.minecraft.world.entity.Entity
import net.minecraft.world.entity.EntityType
import net.minecraft.world.level.Level
import net.minecraftforge.network.NetworkHooks

class PortalEntity(et: EntityType<*>, level: Level) : Entity(et, level) {
    var data: Data = Data()
    private var cameraNetworkId = -1

    constructor(level: Level, portal: Int) : this(ModRegistries.PORTAL_ENTITY.get(), level) {
        require(portal != 0)
        this.data = Data(portal)
    }

    override fun defineSynchedData() {}

    override fun readAdditionalSaveData(tag: CompoundTag) {
        this.data = JsonHelper.get().fromJson(tag.getString("portaldata"), Data::class.java)
    }

    override fun addAdditionalSaveData(tag: CompoundTag) {
        tag.putString("portaldata", JsonHelper.get().toJson(this.data))
    }

    override fun getAddEntityPacket(): Packet<*> {
        return NetworkHooks.getEntitySpawningPacket(this)
    }

    override fun onAddedToWorld() {
        super.onAddedToWorld()
        if (!this.level.isClientSide()) {
            this.update()
            this.connected?.update()
        }
    }

    private fun update() {
        require(!this.level.isClientSide() && this.isAddedToWorld && this.data.id != 0)

        if (WORLD_DATA.get() == null) WORLD_DATA.clear()  // TODO: fix
        WORLD_DATA.get().PORTALS.getOrPut(this.data.id, ::HashSet).add(this.location!!)
        LOADED_PORTALS.getOrPut(this.data.id, ::HashSet).add(this)

        val camera = this.camera ?: CameraEntity(this.level)
        camera.setPos(this.x, this.y, this.z)
        camera.xRot = this.xRot
        camera.yRot = this.yRot
        if (!camera.isAddedToWorld) level.addFreshEntity(camera)
        this.cameraNetworkId = camera.id

        UpdatePortalMsg(this.id, this.data, camera.id).sendToAllClients()
    }

    fun handleMsg(msg: UpdatePortalMsg) {
        require(this.level.isClientSide())
        this.data = msg.data
    }

    override fun onRemovedFromWorld() {
        super.onRemovedFromWorld()
        LOADED_PORTALS[this.data.id]?.remove(this)
        this.camera?.discardOnNextTick()
        this.cameraNetworkId = -1
    }

    override fun getDisplayName(): Component {
        return if (this.connected == null) {
            Component.literal("No Connection")
        } else {
            Component.literal(this.connected!!.location.toString())
        }
    }

    val connected: PortalEntity?
        get() = LOADED_PORTALS[this.data.id]?.firstOrNull {
            it.isAddedToWorld && it != this
        }

    val camera: CameraEntity?
        get() {
            val e = level.getEntity(cameraNetworkId)
            return if (e is CameraEntity && e.isValid()) e else null
        }

    data class Data(var id: Int = 0, var extra: Boolean = true)

    companion object {
        val WORLD_DATA =
            DataWrapper.global(WorldData::class.java).saved<GlobalDataWrapper<WorldData>>()
                .synced<GlobalDataWrapper<WorldData>>().named<GlobalDataWrapper<WorldData>>("global_portal_locations")

        val LOADED_PORTALS = HashMap<Int, HashSet<PortalEntity>>()
    }

    class WorldData {
        val PORTALS = HashMap<Int, HashSet<Location>>()
    }
}

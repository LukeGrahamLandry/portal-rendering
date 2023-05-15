package ca.lukegrahamlandry.portals.common.game

import ca.lukegrahamlandry.lib.base.json.JsonHelper
import ca.lukegrahamlandry.lib.data.DataWrapper
import ca.lukegrahamlandry.lib.data.impl.GlobalDataWrapper
import ca.lukegrahamlandry.portals.common.Location
import ca.lukegrahamlandry.portals.common.ModRegistries
import ca.lukegrahamlandry.portals.common.location
import net.minecraft.nbt.CompoundTag
import net.minecraft.network.chat.Component
import net.minecraft.network.protocol.Packet
import net.minecraft.network.syncher.EntityDataAccessor
import net.minecraft.network.syncher.EntityDataSerializers
import net.minecraft.network.syncher.SynchedEntityData
import net.minecraft.world.InteractionHand
import net.minecraft.world.InteractionResult
import net.minecraft.world.entity.Entity
import net.minecraft.world.entity.EntityType
import net.minecraft.world.entity.player.Player
import net.minecraft.world.level.Level
import net.minecraftforge.network.NetworkHooks

class PortalEntity(et: EntityType<*>, level: Level) : Entity(et, level) {
    private lateinit var data: Data

    constructor(level: Level, portal: Int) : this(ModRegistries.PORTAL_ENTITY.get(), level) {
        require(portal != 0)
        this.data = Data(portal)
    }

    override fun defineSynchedData() {
        this.entityData.define(DATA, "{}")
    }

    override fun onSyncedDataUpdated(pKey: EntityDataAccessor<*>) {
        super.onSyncedDataUpdated(pKey)
        if (DATA.equals(pKey)) {
            if (this.level.isClientSide()) {
                this.data = JsonHelper.get().fromJson(this.entityData.get(DATA), Data::class.java)
            }
            if (WORLD_DATA.get() == null) {  // TODO: fix
                WORLD_DATA.clear()
            }
            WORLD_DATA.get().PORTALS.getOrPut(this.data.id, ::HashSet).add(this.location!!)
        }
    }

    fun syncData() {
        require(!this.level.isClientSide())
        this.entityData.set(DATA, JsonHelper.get().toJson(this.data))
    }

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
        this.syncData()
        LOADED_PORTALS.getOrPut(this.data.id, ::HashSet).add(this)
    }

    override fun onRemovedFromWorld() {
        super.onRemovedFromWorld()
        LOADED_PORTALS.get(this.data.id)?.remove(this)
    }

    override fun getDisplayName(): Component {
        return if (this.connected == null) {
            Component.literal("No Connection")
        } else {
            Component.literal(this.connected!!.location.toString())
        }
    }

    override fun isPickable() = true

    override fun interact(pPlayer: Player, pHand: InteractionHand): InteractionResult {
        pPlayer.displayClientMessage(this.displayName, true)
        return super.interact(pPlayer, pHand)
    }

    val connected: PortalEntity?
        get() = LOADED_PORTALS[this.data.id]?.firstOrNull {
            it.isAddedToWorld && it != this
        }

    data class Data(var id: Int)

    companion object {
        val WORLD_DATA =
            DataWrapper.global(WorldData::class.java).saved<GlobalDataWrapper<WorldData>>()
                .synced<GlobalDataWrapper<WorldData>>().named<GlobalDataWrapper<WorldData>>("global_portal_locations")

        val LOADED_PORTALS = HashMap<Int, HashSet<PortalEntity>>()
        private val DATA = SynchedEntityData.defineId(
            PortalEntity::class.java, EntityDataSerializers.STRING
        )
    }

    class WorldData {
        val PORTALS = HashMap<Int, HashSet<Location>>()
    }
}

package ca.lukegrahamlandry.portals.common.game

import ca.lukegrahamlandry.portals.common.ModRegistries
import net.minecraft.nbt.CompoundTag
import net.minecraft.network.protocol.Packet
import net.minecraft.world.entity.Entity
import net.minecraft.world.entity.EntityType
import net.minecraft.world.level.Level
import net.minecraftforge.network.NetworkHooks

class CameraEntity(et: EntityType<*>, level: Level) : Entity(et, level) {
    private var forgotten = false

    constructor(level: Level) : this(ModRegistries.CAMERA_ENTITY.get(), level)

    override fun defineSynchedData() {}
    override fun readAdditionalSaveData(tag: CompoundTag) {
        this.forgotten = tag.getBoolean("forgotten")
    }

    override fun addAdditionalSaveData(tag: CompoundTag) {
        tag.putBoolean("forgotten", this.forgotten)
    }

    override fun getAddEntityPacket(): Packet<*> {
        return NetworkHooks.getEntitySpawningPacket(this)
    }

    override fun tick() {
        super.tick()
        if (!this.level.isClientSide() && this.forgotten) this.discard()
    }

    fun discardOnNextTick() {
        this.forgotten = true
    }

    fun isValid() = !this.forgotten && this.isAlive && this.isAddedToWorld
}
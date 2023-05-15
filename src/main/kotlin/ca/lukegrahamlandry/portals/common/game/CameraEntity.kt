package ca.lukegrahamlandry.portals.common.game

import net.minecraft.client.Minecraft
import net.minecraft.nbt.CompoundTag
import net.minecraft.network.protocol.Packet
import net.minecraft.world.entity.Entity
import net.minecraft.world.entity.EntityType
import net.minecraft.world.level.Level
import net.minecraftforge.network.NetworkHooks

class CameraEntity(et: EntityType<*>, level: Level) : Entity(et, level) {
    constructor() : this(EntityType.ARMOR_STAND, Minecraft.getInstance().level!!)
    override fun defineSynchedData() {}
    override fun readAdditionalSaveData(tag: CompoundTag) {}
    override fun addAdditionalSaveData(tag: CompoundTag) {}
    override fun getAddEntityPacket(): Packet<*> {
        return NetworkHooks.getEntitySpawningPacket(this)
    }
}
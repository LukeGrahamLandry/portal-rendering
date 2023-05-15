package ca.lukegrahamlandry.portals.common

import ca.lukegrahamlandry.portals.ModMain
import ca.lukegrahamlandry.portals.common.game.PortalStoneItem
import net.minecraft.core.BlockPos
import net.minecraft.resources.ResourceKey
import net.minecraft.world.entity.Entity
import net.minecraft.world.entity.item.ItemEntity
import net.minecraft.world.item.Items
import net.minecraft.world.level.Level
import net.minecraftforge.event.entity.EntityLeaveLevelEvent

object ServerEvents {
    private var REMOVING = false

    @JvmStatic
    fun onEnderPearlDie(event: EntityLeaveLevelEvent) {
        if (event.level.isClientSide() || event.entity !is ItemEntity || REMOVING) return
        val e = event.entity as ItemEntity;
        if (e.item.item == Items.ENDER_PEARL) {
            ModMain.LOGGER.debug("create portal stones")
            REMOVING = true
            PortalStoneItem.create(e)
            REMOVING = false
        }
    }
}

data class Location(val pos: BlockPos, val dimension: ResourceKey<Level>)

val Entity.location: Location?
    get() = if (this.isAddedToWorld) {
        Location(this.blockPosition(), this.level.dimension())
    } else {
        null
    }

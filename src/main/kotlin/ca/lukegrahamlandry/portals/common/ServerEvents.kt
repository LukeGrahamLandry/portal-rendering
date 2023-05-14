package ca.lukegrahamlandry.portals.common

import ca.lukegrahamlandry.portals.common.game.PortalStoneItem
import ca.lukegrahamlandry.portals.java.ModMain
import net.minecraft.core.BlockPos
import net.minecraft.resources.ResourceKey
import net.minecraft.world.entity.Entity
import net.minecraft.world.entity.item.ItemEntity
import net.minecraft.world.level.Level
import net.minecraftforge.common.Tags
import net.minecraftforge.event.entity.EntityLeaveLevelEvent
import net.minecraftforge.eventbus.api.SubscribeEvent
import net.minecraftforge.fml.common.Mod

@Mod.EventBusSubscriber(modid = ModMain.MOD_ID, bus = Mod.EventBusSubscriber.Bus.FORGE)
object ServerEvents {
    @SubscribeEvent
    fun onEnderPearlDie(event: EntityLeaveLevelEvent) {
        if (!event.level.isClientSide || event.entity !is ItemEntity) return
        val e = event.entity as ItemEntity;
        if (e.item.`is`(Tags.Items.ENDER_PEARLS)) {
            PortalStoneItem.create(e)
        }
    }
}

class Location(pos: BlockPos, dimension: ResourceKey<Level>)

val Entity.location: Location?
    get() = if (this.isAddedToWorld) {
        Location(this.blockPosition(), this.level.dimension())
    } else {
        null
    }

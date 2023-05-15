package ca.lukegrahamlandry.portals.common.game

import ca.lukegrahamlandry.portals.ModMain
import ca.lukegrahamlandry.portals.common.ModRegistries
import net.minecraft.nbt.CompoundTag
import net.minecraft.world.InteractionResult
import net.minecraft.world.entity.item.ItemEntity
import net.minecraft.world.item.CreativeModeTab
import net.minecraft.world.item.Item
import net.minecraft.world.item.ItemStack
import net.minecraft.world.item.context.UseOnContext
import kotlin.random.Random

class PortalStoneItem : Item(Properties().tab(CreativeModeTab.TAB_TRANSPORTATION).fireResistant()) {
    override fun useOn(pContext: UseOnContext): InteractionResult {
        if (!pContext.level.isClientSide()) {
            pContext.itemInHand.shrink(1);
            val id = pContext.itemInHand.tag?.getInt("portal_id")!!
            ModMain.LOGGER.debug("create portal {}", id)
            val portal = PortalEntity(pContext.level, id)
            portal.setPos(pContext.clickLocation)
            portal.xRot = pContext.player!!.xRot
            portal.yRot = pContext.player!!.yRot
            pContext.level.addFreshEntity(portal)
        }
        return InteractionResult.CONSUME
    }

    companion object {
        fun create(ingredient: ItemEntity) {
            require(!ingredient.level.isClientSide)

            val tag = CompoundTag();
            tag.putInt("portal_id", Random.nextInt())
            val left = ItemStack(ModRegistries.PORTAL_STONE_LEFT.get())
            val right = ItemStack(ModRegistries.PORTAL_STONE_RIGHT.get())
            left.tag = tag.copy()
            right.tag = tag
            ingredient.spawnAtLocation(left, 1.0F)
            ingredient.spawnAtLocation(right, 1.0F)
            ingredient.discard()
        }
    }
}

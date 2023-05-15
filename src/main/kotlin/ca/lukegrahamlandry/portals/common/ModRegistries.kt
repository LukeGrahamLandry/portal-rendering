package ca.lukegrahamlandry.portals.common

import ca.lukegrahamlandry.lib.registry.RegistryWrapper
import ca.lukegrahamlandry.portals.ModMain
import ca.lukegrahamlandry.portals.common.game.CameraEntity
import ca.lukegrahamlandry.portals.common.game.PortalEntity
import ca.lukegrahamlandry.portals.common.game.PortalStoneItem
import net.minecraft.core.Registry
import net.minecraft.world.entity.EntityType
import net.minecraft.world.entity.MobCategory

object ModRegistries {
    private val ITEMS = RegistryWrapper.create(Registry.ITEM, ModMain.MOD_ID)!!
    private val ENTITIES = RegistryWrapper.create(Registry.ENTITY_TYPE, ModMain.MOD_ID)!!

    val PORTAL_ENTITY = ENTITIES.register("portal") {
        EntityType.Builder.of(::PortalEntity, MobCategory.MISC).build("portal")
    }!!

    val CAMERA_ENTITY = ENTITIES.register("camera") {
        EntityType.Builder.of(::CameraEntity, MobCategory.MISC).sized(0.25F, 0.25F).build("camera")
    }!!

    val PORTAL_STONE_LEFT = ITEMS.register("portal_stone_left", ::PortalStoneItem)!!
    val PORTAL_STONE_RIGHT = ITEMS.register("portal_stone_right", ::PortalStoneItem)!!


    fun init() {
        // just class load it
    }
}
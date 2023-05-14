package ca.lukegrahamlandry.portals.common

import ca.lukegrahamlandry.portals.common.game.PortalEntity
import net.minecraft.world.entity.EntityType
import net.minecraft.world.entity.MobCategory
import net.minecraftforge.registries.DeferredRegister
import net.minecraftforge.registries.ForgeRegistries

object ModRegistries {
    val ENTITIES = DeferredRegister.create(ForgeRegistries.ENTITY_TYPES, ModMain.MOD_ID)

    val PORTAL_ENTITY = ENTITIES.register("portal") {
        EntityType.Builder.of(::PortalEntity, MobCategory.MISC).build("portal")
    }
}
package ca.lukegrahamlandry.portals.client

import ca.lukegrahamlandry.portals.common.game.PortalEntity
import net.minecraft.client.renderer.entity.EntityRenderer
import net.minecraft.client.renderer.entity.EntityRendererProvider.Context
import net.minecraft.resources.ResourceLocation

class PortalEntityRenderer(ctx: Context): EntityRenderer<PortalEntity>(ctx) {
    override fun getTextureLocation(self: PortalEntity): ResourceLocation = ResourceLocation("textures/entity/zombie/zombie.png")
}
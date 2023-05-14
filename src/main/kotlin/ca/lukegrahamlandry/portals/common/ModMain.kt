package ca.lukegrahamlandry.portals.common

import net.minecraftforge.fml.common.Mod
import org.apache.logging.log4j.LogManager
import thedarkcolour.kotlinforforge.forge.MOD_BUS

@Mod(ModMain.MOD_ID)
object ModMain {
    const val MOD_ID = "portals"
    val LOGGER = LogManager.getLogger(MOD_ID)

    init {
        ModRegistries.ENTITIES.register(MOD_BUS)
    }
}
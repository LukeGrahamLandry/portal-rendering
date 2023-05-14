package ca.lukegrahamlandry.portals.common

import net.minecraftforge.fml.common.Mod
import org.apache.logging.log4j.Level
import org.apache.logging.log4j.LogManager
import org.apache.logging.log4j.Logger
import thedarkcolour.kotlinforforge.forge.MOD_BUS

@Mod(ModMain.MOD_ID)
object ModMain {
    const val MOD_ID = "portals"

    // the logger for our mod
    val LOGGER: Logger = LogManager.getLogger(MOD_ID)

    init {
        LOGGER.log(Level.INFO, "Hello world!")

        ModRegistries.ENTITIES.register(MOD_BUS)
    }
}
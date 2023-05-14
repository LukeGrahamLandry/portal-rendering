package ca.lukegrahamlandry.portals.java;

import ca.lukegrahamlandry.portals.common.ModRegistries;
import net.minecraftforge.fml.common.Mod;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

@Mod(ModMain.MOD_ID)
public class ModMain {
    public static final String MOD_ID = "portals";
    public static final Logger LOGGER = LogManager.getLogger(MOD_ID);


    public ModMain() {
        ModRegistries.INSTANCE.init();
    }
}

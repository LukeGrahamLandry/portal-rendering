package ca.lukegrahamlandry.portals;

import ca.lukegrahamlandry.lib.network.NetworkWrapper;
import ca.lukegrahamlandry.portals.client.ClientInit;
import ca.lukegrahamlandry.portals.common.ModRegistries;
import ca.lukegrahamlandry.portals.common.ServerEvents;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.fml.DistExecutor;
import net.minecraftforge.fml.common.Mod;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

@Mod(ModMain.MOD_ID)
public class ModMain {
    public static final String MOD_ID = "portals";
    public static final Logger LOGGER = LogManager.getLogger(MOD_ID);

    public ModMain() {
        ModRegistries.INSTANCE.init();

        MinecraftForge.EVENT_BUS.addListener(ServerEvents::onEnderPearlDie);
        DistExecutor.safeRunWhenOn(Dist.CLIENT, () -> ClientInit::registerEvents);
        NetworkWrapper.handshake(ModMain.MOD_ID, "1");
    }
}

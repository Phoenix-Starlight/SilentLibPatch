package org.fury_phoenix.silentlibpatch;

import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

@Mod(
    modid = SilentLibPatch.MODID,
    name = "Silent Lib Patch",
    version = "1.0",
    clientSideOnly = true,
    acceptableRemoteVersions = "*",
    acceptableSaveVersions = "*"
)
public class SilentLibPatch {
    public static final String MODID = "silentlibpatch";
    public static final Logger LOGGER = LogManager.getLogger(MODID);
}

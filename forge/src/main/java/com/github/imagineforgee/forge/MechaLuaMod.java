package com.github.imagineforgee.forge;

import com.github.imagineforgee.common.mechalua.events.EventBus;
import com.github.imagineforgee.common.mechalua.lua.LuaScriptManager;
import com.mojang.logging.LogUtils;
import net.minecraftforge.fml.common.Mod;
import org.slf4j.Logger;

import java.io.File;

@Mod(MechaLuaMod .MODID)
public class MechaLuaMod  {

    public static final String MODID = "mechalua";
    private static final Logger LOGGER = LogUtils.getLogger();

    public MechaLuaMod() {

        EventBus commonBus = new EventBus();
        new ForgeEventBridge(commonBus);

        File scriptFolder = new File("scripts");
        LuaScriptManager manager = new LuaScriptManager(commonBus, scriptFolder);
    }

}

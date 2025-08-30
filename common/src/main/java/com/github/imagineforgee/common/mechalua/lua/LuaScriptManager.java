package com.github.imagineforgee.common.mechalua.lua;

import com.github.imagineforgee.common.mechalua.events.EventBus;
import org.luaj.vm2.Globals;
import org.luaj.vm2.LuaValue;
import org.luaj.vm2.lib.jse.JsePlatform;

import java.io.File;
import java.io.FileReader;

public class LuaScriptManager {

    private final Globals globals;

    public LuaScriptManager(EventBus eventBus, File scriptFolder) {
        this.globals = JsePlatform.standardGlobals();
        new EventLib(eventBus).call(LuaValue.valueOf("EventAPI"), globals);

        loadScripts(scriptFolder);
    }

    private void loadScripts(File folder) {
        if (!folder.exists()) {
            folder.mkdirs();
            return;
        }

        File[] files = folder.listFiles((dir, name) -> name.endsWith(".lua"));
        if (files == null) return;

        for (File file : files) {
            try (FileReader reader = new FileReader(file)) {
                globals.load(reader, file.getName()).call();
                System.out.println("Loaded Lua script: " + file.getName());
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public Globals getGlobals() {
        return globals;
    }
}

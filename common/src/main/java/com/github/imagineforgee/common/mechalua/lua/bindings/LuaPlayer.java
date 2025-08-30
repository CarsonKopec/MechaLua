package com.github.imagineforgee.common.mechalua.lua.bindings;

import com.github.imagineforgee.common.mechalua.lua.LuaBind;
import com.github.imagineforgee.common.mechalua.lua.LuaWrapper;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Player;
import org.luaj.vm2.LuaTable;

@LuaWrapper
public class LuaPlayer {
    private final Player player;

    public LuaPlayer(Player player) {
        this.player = player;
    }

    @LuaBind
    public String getName() {
        return player.getName().getString();
    }

    @LuaBind
    public void sendMessage(String message) {
        player.sendSystemMessage(Component.literal(message));
    }

    @LuaBind
    public float getHealth() {
        return player.getHealth();
    }

    @LuaBind
    public LuaTable getPosition() {
        LuaTable pos = new LuaTable();
        pos.set("x", player.getX());
        pos.set("y", player.getY());
        pos.set("z", player.getZ());
        return pos;
    }
}

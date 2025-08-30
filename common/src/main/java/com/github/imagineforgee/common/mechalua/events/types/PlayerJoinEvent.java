package com.github.imagineforgee.common.mechalua.events.types;

import com.github.imagineforgee.common.mechalua.lua.LuaBind;
import com.github.imagineforgee.common.mechalua.lua.bindings.LuaPlayer;
import net.minecraft.world.entity.player.Player;

public class PlayerJoinEvent extends Event {
    private final LuaPlayer player;

    public PlayerJoinEvent(Player player) {
        this.player = new LuaPlayer(player);
    }

    @LuaBind
    public LuaPlayer getPlayer() {
        return player;
    }
}

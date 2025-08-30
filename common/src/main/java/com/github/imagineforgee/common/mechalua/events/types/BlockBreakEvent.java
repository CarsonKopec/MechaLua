package com.github.imagineforgee.common.mechalua.events.types;

import com.github.imagineforgee.common.mechalua.lua.LuaBind;
import com.github.imagineforgee.common.mechalua.lua.bindings.LuaBlockPos;
import com.github.imagineforgee.common.mechalua.lua.bindings.LuaPlayer;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.player.Player;

public class BlockBreakEvent extends Event {
    private final LuaPlayer player;
    private final LuaBlockPos pos;

    public BlockBreakEvent(Player player, BlockPos pos) {
        this.player = new LuaPlayer(player);
        this.pos = new LuaBlockPos(pos);
    }

    @LuaBind
    public LuaPlayer getPlayer() {
        return player;
    }

    @LuaBind
    public LuaBlockPos getPos() {
        return pos;
    }
}

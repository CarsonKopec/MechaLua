package com.github.imagineforgee.common.mechalua.lua.bindings;

import com.github.imagineforgee.common.mechalua.lua.LuaBind;
import com.github.imagineforgee.common.mechalua.lua.LuaWrapper;
import net.minecraft.core.BlockPos;
import org.luaj.vm2.LuaTable;

@LuaWrapper
public class LuaBlockPos {
    private final BlockPos pos;

    public LuaBlockPos(BlockPos pos) {
        this.pos = pos;
    }

    @LuaBind
	public int getX() { return pos.getX(); }
    @LuaBind
    public int getY() { return pos.getY(); }
    @LuaBind
    public int getZ() { return pos.getZ(); }
}

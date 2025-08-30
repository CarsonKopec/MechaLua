package com.github.imagineforgee.common.mechalua.lua;

import com.github.imagineforgee.common.mechalua.Constants;
import com.github.imagineforgee.common.mechalua.events.EventBus;
import com.github.imagineforgee.common.mechalua.events.types.*;
import org.luaj.vm2.LuaTable;
import org.luaj.vm2.LuaValue;
import org.luaj.vm2.lib.TwoArgFunction;

public class EventLib extends TwoArgFunction {

    private final EventBus eventBus;

    public EventLib(EventBus eventBus) {
        this.eventBus = eventBus;
    }

    @Override
    public LuaValue call(LuaValue modname, LuaValue env) {
        LuaTable lib = new LuaTable();

        lib.set("on", new OnFunction(eventBus));
        lib.set("EventType", createEventTypeTable());

        env.set("EventAPI", lib);
        return lib;
    }

    private LuaTable createEventTypeTable() {
        LuaTable table = new LuaTable();
        for (EventType type : EventType.values()) {
            table.set(type.name(), LuaValue.valueOf(type.name()));
        }
        return table;
    }

    static class OnFunction extends TwoArgFunction {

        private final EventBus eventBus;

        public OnFunction(EventBus eventBus) {
            this.eventBus = eventBus;
        }

        @Override
        public LuaValue call(LuaValue eventType, LuaValue callback) {
            EventType type = EventType.valueOf(eventType.checkjstring());

            eventBus.subscribe(type.getEventClass(), e -> {
                try {
                    Constants.LUA_LOGGER.info("[LuaEvent] " + e.getClass().getSimpleName() + " triggered");

                    // Convert event to Lua table
                    LuaTable eventTable = convertEventToTable(e);

                    // Call Lua callback safely
                    try {
                        callback.call(eventTable);
                        Constants.LUA_LOGGER.info("[LuaEvent] Lua callback executed successfully");
                    } catch (Exception luaEx) {
                        Constants.LUA_LOGGER.error("[LuaEvent] Lua callback failed!", luaEx);
                    }

                } catch (Exception ex) {
                    Constants.LUA_LOGGER.error("[LuaEvent] Failed to convert event: " + e.getClass().getSimpleName(), ex);
                }
            });

            return LuaValue.NIL;
        }
    }

    private static LuaTable convertEventToTable(Event e) {
        LuaTable table = new LuaTable();

        if (e instanceof PlayerJoinEvent join) {
            Constants.LUA_LOGGER.debug("[LuaEvent] PlayerJoinEvent fired");
            table.set("player", LuaBinder.bind(join.getPlayer()));
        } else if (e instanceof BlockBreakEvent breakEvent) {
            Constants.LUA_LOGGER.debug("[LuaEvent] BlockBreakEvent fired");
            table.set("player", LuaBinder.bind(breakEvent.getPlayer()));
            table.set("blockPos", LuaBinder.bind(breakEvent.getPos()));
        } else {
            Constants.LUA_LOGGER.warn("[LuaEvent] Unknown event type: " + e.getClass().getSimpleName());
        }

        return table;
    }
}

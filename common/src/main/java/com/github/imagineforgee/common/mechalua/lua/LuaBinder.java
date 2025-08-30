package com.github.imagineforgee.common.mechalua.lua;

import com.github.imagineforgee.common.mechalua.Constants;
import org.luaj.vm2.*;
import org.luaj.vm2.lib.VarArgFunction;
import org.luaj.vm2.lib.jse.CoerceJavaToLua;
import org.luaj.vm2.lib.jse.CoerceLuaToJava;

import java.lang.reflect.Method;

public class LuaBinder {

    public static LuaTable bind(Object wrapper) {
        LuaTable table = new LuaTable();

        for (Method method : wrapper.getClass().getDeclaredMethods()) {
            if (method.isAnnotationPresent(LuaBind.class)) {
                String luaName = method.getAnnotation(LuaBind.class).value();
                if (luaName.isEmpty()) {
                    luaName = method.getName();
                }

                table.set(luaName, new VarArgFunction() {
                    @Override
                    public Varargs invoke(Varargs args) {
                        try {
                            int paramCount = method.getParameterCount();
                            Object[] javaArgs = new Object[paramCount];

                            int offset = args.narg() - paramCount;

                            for (int i = 0; i < paramCount; i++) {
                                LuaValue lv = args.arg(i + 1 + offset);
                                javaArgs[i] = CoerceLuaToJava.coerce(lv, method.getParameterTypes()[i]);
                            }

                            StringBuilder argLog = new StringBuilder();
                            for (Object a : javaArgs) {
                                argLog.append(a).append(", ");
                            }
                            Constants.LUA_LOGGER.info("[LuaBinder] Calling " + wrapper.getClass().getSimpleName() +
                                    "." + method.getName() + "(" + argLog + ")");

                            Object result = method.invoke(wrapper, javaArgs);

                            if (result == null) {
                                Constants.LUA_LOGGER.info("[LuaBinder] Result: null");
                                return LuaValue.NIL;
                            } else if (result.getClass().isAnnotationPresent(LuaWrapper.class)) {
                                Constants.LUA_LOGGER.info("[LuaBinder] Result is LuaWrapper: " + result.getClass().getSimpleName());
                                return LuaBinder.bind(result);
                            } else {
                                Constants.LUA_LOGGER.info("[LuaBinder] Result: " + result);
                                return CoerceJavaToLua.coerce(result);
                            }

                        } catch (Exception e) {
                            Constants.LUA_LOGGER.error("[LuaBinder] Failed to call " + method.getName(), e);
                            throw new RuntimeException("LuaBinder failed on " + method.getName(), e);
                        }
                    }
                });
            }
        }

        LuaTable metatable = new LuaTable();
        metatable.set("__index", table);
        table.setmetatable(metatable);

        return table;
    }
}

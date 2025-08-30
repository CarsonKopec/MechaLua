package com.github.imagineforgee.common.mechalua.lua;

import org.luaj.vm2.LuaTable;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.TYPE_USE)
public @interface LuaWrapper {
    String value() default "";
}
package com.github.imagineforgee.common.mechalua.lua;

import java.lang.annotation.*;

@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.METHOD)
public @interface LuaBind {
    String value() default "";
}

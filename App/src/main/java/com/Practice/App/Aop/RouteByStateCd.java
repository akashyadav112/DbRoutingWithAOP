package com.Practice.App.Aop;

import java.lang.annotation.*;

@Target(ElementType.METHOD)   // can be used on methods
@Retention(RetentionPolicy.RUNTIME)  // available at runtime for AOP
@Documented
public @interface RouteByStateCd {

    // Name of the method parameter that contains stateCd
    String param();
}


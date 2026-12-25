package com.ozh.sendfile.webServer.routeUtil;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.METHOD)
public @interface RouteMethod {
    public static enum InnerMethod {
        POST , GET 
    }

    InnerMethod value() default RouteMethod.InnerMethod.GET;
}

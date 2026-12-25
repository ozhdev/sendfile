package com.ozh.sendfile.webServer.server.AOP;

import java.lang.reflect.Method;
import java.lang.reflect.Proxy;

import org.jetbrains.annotations.NotNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.ozh.sendfile.webServer.routeUtil.RouteMethod;
import com.ozh.sendfile.webServer.routeUtil.RouteMethodStr;
import com.ozh.sendfile.webServer.server.JsonResponder;
import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpHandler;

public class RouteHandlerProxy {

    static final String METHOD_NAME = "handle";
    static final Logger systemLogger = LoggerFactory.getLogger(RouteHandlerProxy.class);
    
    private static boolean verifyParamter (@NotNull String methodName , Method method, Object[] args , int argsNum) {
        if (methodName.equals(method.getName()) && args.length == argsNum) {
            return true;
        }
        return false;
   }

    public static HttpHandler wrap(@NotNull HttpHandler httpHandler) {
    String required = null;
        try {
            Method realMethod = httpHandler.getClass().getMethod(METHOD_NAME, HttpExchange.class);
            RouteMethod ann = realMethod.getAnnotation(RouteMethod.class);
            if (ann != null) {required = ann.value().name();}
        } catch (Exception e) {
            e.printStackTrace();
            systemLogger.error(e.getMessage());
            return null;
        }

       final String requiredFinal = required;

       return (HttpHandler) Proxy.newProxyInstance(
        httpHandler.getClass().getClassLoader() ,
        new Class<?>[]{HttpHandler.class} , 
            (proxy , method , args) -> {
                if (verifyParamter(METHOD_NAME, method, args, 1) 
                    && args[0] instanceof HttpExchange) {
                        HttpExchange httpExchange = (HttpExchange)args[0];

                        Method realmMethod = httpHandler.getClass().getMethod(METHOD_NAME, HttpExchange.class);
                        RouteMethod routeMethodEnum = realmMethod.getAnnotation(RouteMethod.class);

                        if (httpExchange != null) {
                            String requestMethodStr = httpExchange.getRequestMethod();
                            String setMethodStr = RouteMethodStr.getRouteMethodStr(routeMethodEnum.value());
                            
                            if (!requestMethodStr.equals(setMethodStr)) {
                                if (setMethodStr.equals("GET")) {
                                    JsonResponder.sendResponse(httpExchange, 405,
                                         "Only suport GET reqeust");
                                    return null;
                                }
                                
                                JsonResponder.sendResponse(httpExchange, 405, "Only suport POST requst");
                                return null;
                            }
                        }
                }
            try {
                return method.invoke(httpHandler, args);
            } catch (Exception e) {
                e.printStackTrace();
                systemLogger.error(e.getMessage());
                throw e;
            }
        });
    }
}
 
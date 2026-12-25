package com.ozh.sendfile.AOP;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.ozh.sendfile.Unfinished;

public class UnfinishedMethodProxy {
    
    private final static Logger systemLogger = LoggerFactory.getLogger(UnfinishedMethodProxy.class);

    public static <T> T wrap(T target , Class<T> iface) {
        return (T)Proxy.newProxyInstance(
            target.getClass().getClassLoader(),
            new Class<?>[]{iface},
        (proxy , method , args) -> {
            Unfinished unfinished =  method.getAnnotation(Unfinished.class);
            if (unfinished == null) {
                try {
                    Method realMethod = target.getClass().
                        getMethod(method.getName(), method.getParameterTypes()
                    );

                    unfinished = realMethod.getAnnotation(Unfinished.class);
                } catch (NoSuchMethodException e) {}
            }

                if (unfinished == null) unfinished = target.getClass().getAnnotation(Unfinished.class);

                if (unfinished != null) {
                    systemLogger.warn("{}-{}|{}" , target.getClass()
                        .getSimpleName(), method.getName() , unfinished.value());
                }

                try {
                    return method.invoke(target, args);
                } catch (InvocationTargetException e) {
                    throw e.getCause();
                }
        });
    }

}

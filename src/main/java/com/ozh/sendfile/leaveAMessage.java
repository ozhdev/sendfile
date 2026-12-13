package com.ozh.sendfile;

import java.lang.annotation.*;

@Target({ElementType.METHOD , ElementType.TYPE})
@Retention(RetentionPolicy.RUNTIME)
@Documented
public @interface leaveAMessage {
    String value() default "Leave a message";
}

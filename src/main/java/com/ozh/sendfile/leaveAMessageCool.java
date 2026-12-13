package com.ozh.sendfile;

import java.lang.annotation.*;

@Target({ElementType.METHOD , ElementType.TYPE})
@Retention(RetentionPolicy.RUNTIME)
@Documented
public @interface leaveAMessageCool {
    String value() default "我太他妈酷毙了!";
}

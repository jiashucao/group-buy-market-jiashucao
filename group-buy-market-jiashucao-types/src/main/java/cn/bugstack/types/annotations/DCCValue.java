package cn.bugstack.types.annotations;

import java.lang.annotation.*;

/**
 * File Name   : null.java
 * Project Name: group-buy-market-jiashucao
 * Created Time: 2026-12-23 14:02:06
 * Author      : Jiashu Cao
 * Description : TODO
 */


@Retention(RetentionPolicy.RUNTIME)
@Target({ElementType.FIELD})
@Documented
public @interface DCCValue {

    String value() default "";
}

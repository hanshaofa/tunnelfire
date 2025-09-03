package com.lkt.tunnelFire.web.common.annotation;

import java.lang.annotation.*;

@Target(ElementType.FIELD)
@Retention(RetentionPolicy.RUNTIME)
@Documented
public @interface ExcelTempProperty {
    /**
     * 名称字段名称
     */
    String name() default "";

    //校验类型 1、长度校验 2、字典校验，3、org 4、日期校验 5,user 6区域校验(省市区）
    int type() default 0;

    String format() default "yyyy/MM/dd";

    String code() default "";

    int maxLength() default 1000;

    int index() default 0;

    boolean notNull() default false;




}

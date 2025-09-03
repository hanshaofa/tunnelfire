package com.lkt.tunnelFire.web.syslog.annotation;

import com.lkt.tunnelFire.web.syslog.enums.ModuleEnum;

import java.lang.annotation.*;

@Target(ElementType.METHOD)
@Retention(RetentionPolicy.RUNTIME)
@Documented
public @interface Log {
    /**
     * 操作模块
     */
    ModuleEnum module() default ModuleEnum.SYS_SETTING;

    /**
     * 操作类型
     */
    String type() default "";

    /**
     * 操作说明
     */
    String desc() default "";

}

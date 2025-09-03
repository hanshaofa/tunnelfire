package com.lkt.tunnelFire.common.interceptor;

import com.baomidou.mybatisplus.core.handlers.MetaObjectHandler;
import com.lkt.tunnelFire.common.utils.UserSessionUtils;
import com.lkt.tunnelFire.web.user.entity.SysUser;
import lombok.extern.slf4j.Slf4j;
import org.apache.ibatis.reflection.MetaObject;
import org.springframework.stereotype.Component;

import java.util.Date;

/**
 * 数据库操作拦截
 */
@Component
@Slf4j
public class MetaDataObjectHandler implements MetaObjectHandler {
    /**
     * 插入拦截
     *
     * @param metaObject 元数据
     */
    @Override
    public void insertFill(MetaObject metaObject) {
        log.info("start insert .. ");
        this.setFieldValByName("createTime", new Date().getTime(), metaObject);
        this.setFieldValByName("updateTime", new Date().getTime(), metaObject);
        this.setFieldValByName("isDel", false, metaObject);
    }

    /**
     * 更新拦截
     *
     * @param metaObject 元数据
     */
    @Override
    public void updateFill(MetaObject metaObject) {
        log.info("start update .. ");
        this.setFieldValByName("updateTime", new Date().getTime(), metaObject);
        SysUser curUser = UserSessionUtils.getCurUser();
        if (curUser != null) {
            this.setFieldValByName("updateBy", curUser.getId(), metaObject);
        }

    }
}

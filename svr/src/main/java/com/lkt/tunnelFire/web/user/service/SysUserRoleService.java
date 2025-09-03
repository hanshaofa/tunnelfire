package com.lkt.tunnelFire.web.user.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.lkt.tunnelFire.web.user.entity.SysUserRole;

import java.util.List;

/**
 * <p>
 * 用户角色表关联 服务类
 * </p>
 *
 * @author 肖强
 * @since 2022-05-10
 */
public interface SysUserRoleService extends IService<SysUserRole> {
    /**
     * 给用户设置角色
     *
     * @param userId  用户id
     * @param roleIds 角色id
     */
    void setUserRoles(Integer userId, List<Integer> roleIds);

    /**
     * 获取用户角色
     *
     * @param userId  用户id
     */
    List<SysUserRole> getUserRoles(Integer userId);


    /**
     * 移除用户所有角色
     *
     * @param userId  用户id
     */
    void rmUserRoles(Integer userId);

}

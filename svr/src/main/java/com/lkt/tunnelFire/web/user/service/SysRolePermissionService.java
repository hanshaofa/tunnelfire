package com.lkt.tunnelFire.web.user.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.lkt.tunnelFire.web.user.entity.SysRolePermission;

import java.util.List;


/**
 * <p>
 * 服务类
 * </p>
 *
 * @author 肖强
 * @since 2022-05-09
 */
public interface SysRolePermissionService extends IService<SysRolePermission> {
    /**
     * 查询角色拥有的权限
     *
     * @param roleId 角色id
     * @return SysRolePermission
     */
    List<SysRolePermission> findByRoleId(Integer roleId);

    /**
     * 查询角色拥有的权限
     *
     * @param roleId      角色id
     * @param permissions 权限
     */
    void grandPermission(Integer roleId, List<Integer> permissions);

    /**
     * 查询角色已有的权限
     *
     * @param roleId 角色id
     * @return 权限集合
     */
    List<Integer> selected(Integer roleId);

    /**
     * 查询角色拥有的权限
     *
     * @param roleIds 角色id
     * @return SysRolePermission
     */
    List<SysRolePermission> findByRoleIds(List<Integer> roleIds);




}

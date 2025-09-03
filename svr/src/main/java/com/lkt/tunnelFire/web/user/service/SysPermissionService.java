package com.lkt.tunnelFire.web.user.service;


import com.baomidou.mybatisplus.extension.service.IService;
import com.lkt.tunnelFire.web.user.entity.SysPermission;
import com.lkt.tunnelFire.web.user.vo.*;

import java.util.List;

/**
 * <p>
 * 菜单权限管理 服务类
 * </p>
 *
 * @author 肖强
 * @since 2022-04-28
 */
public interface SysPermissionService extends IService<SysPermission> {
    /**
     * 保存菜单权限
     *
     * @param menuVO menuVO
     */
    void saveSysPermission(MenuVO menuVO);

    /**
     * 列表查询菜单
     *
     * @return MenuTreeVO
     */
    List<MenuTreeVO> listSysPermission();

    /**
     * 列表查询菜单
     *
     * @return MenuTreeVO
     */
    List<MenuTreeVO> listSysPermission2(List<Integer> ids);

    /**
     * 列表查询菜单信息
     *
     * @return MenuTreeVO
     */
    MenuListVO listMenu();


    /**
     * 查询详情
     *
     * @return MenuTreeVO
     */
    MenuDetailVO sysPermissionDetail(Integer id);


    /**
     * 删除菜单
     *
     * @return MenuTreeVO
     */
    void del(Integer id);

    /**
     * 修改菜单
     *
     * @return MenuTreeVO
     */
    void update(MenuVO menuVO);

    /**
     * 通过 id 查找权限列表
     *
     * @param ids ids
     * @return 权限列表
     */
    List<SysPermission> getPermissionSByIds(List<Integer> ids);

     List<MenuTreeVO> menuChildren(MenuTreeVO parent, List<MenuTreeVO> all);


}

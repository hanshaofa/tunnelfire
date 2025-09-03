package com.lkt.tunnelFire.web.user.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.lkt.tunnelFire.web.common.vo.PageResultVO;
import com.lkt.tunnelFire.web.user.entity.SysRole;
import com.lkt.tunnelFire.web.user.vo.RoleGrandVO;
import com.lkt.tunnelFire.web.user.vo.RoleInfoVO;
import com.lkt.tunnelFire.web.user.vo.RoleListVO;

import java.util.List;


/**
 * <p>
 * 角色管理 服务类
 * </p>
 *
 * @author 肖强
 * @since 2022-05-09
 */
public interface SysRoleService extends IService<SysRole> {
    /**
     * 新增角色
     *
     * @param roleInfoVO 角色信息
     */
    SysRole add(RoleInfoVO roleInfoVO);

    /**
     * 新增角色
     *
     * @param roleInfoVO 角色信息
     */
    void update(RoleInfoVO roleInfoVO);

    /**
     * 通过名称获取角色
     *
     * @param name 角色名称
     * @return SysRole
     */
    SysRole getRoleByName(String name);


    /**
     * 通过code获取角色
     *
     * @param code 角色编码
     * @return SysRole
     */
    SysRole getRoleByCode(String code);

    /**
     * 删除角色
     *
     * @param id id
     */
    void delete(Integer id);

    /**
     * 删除角色
     *
     * @return RoleInfoVO 结果
     */
    PageResultVO<RoleListVO> roleList(String name, Long current, Long pageSize, String order, String column);

    /**
     * 授权
     *
     * @param roleGrandVO 授权
     */
    void grant(RoleGrandVO roleGrandVO);

    /**
     * 获取制定id
     */
    List<SysRole> getRolesByIds(List<Integer> ids);
}

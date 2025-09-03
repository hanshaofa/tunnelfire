package com.lkt.tunnelFire.web.user.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.lkt.tunnelFire.web.user.entity.SysUser;
import com.lkt.tunnelFire.web.user.vo.UserListVO;

import java.util.List;

/**
 * <p>
 * 系统用户表 服务类
 * </p>
 *
 * @author 肖强
 * @since 2022-04-25
 */
public interface SysUserService extends IService<SysUser> {
    /**
     * 通过账号查询用户名
     * @param account 账号
     * @return 系统用户信息
     */
    SysUser findUserByAccount(String account);

    /**
     * id查询用户名
     * @param id id
     * @return 系统用户信息
     */
    String findUserNameById(Integer id);


    /**
     * 查询用户通过用户名
     */
    SysUser findUserByName(String name);

    List<SysUser> getUserListByOrgS(List<Integer> orgIds);


    /**
     * 当前机构所有用户及下级机构用户
     */
    List<UserListVO> getUserListByOrg(Integer orgId);

    /**
     * 指定机构所有用户
     * @param orgId
     * @return
     */
    List<Integer> getCurUseList(Integer orgId);


}

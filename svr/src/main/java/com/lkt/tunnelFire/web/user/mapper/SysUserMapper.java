package com.lkt.tunnelFire.web.user.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.lkt.tunnelFire.web.user.entity.SysOrg;
import com.lkt.tunnelFire.web.user.entity.SysUser;

import java.util.List;

/**
 * <p>
 * 系统用户表 Mapper 接口
 * </p>
 *
 * @author 肖强
 * @since 2022-04-25
 */
public interface SysUserMapper extends BaseMapper<SysUser> {

    /**
     * 获取所有用户
     */
    List<SysUser> getAllUser();
    /**
     * 获取所有机构
     */
    List<SysOrg> getAllOrg();

    /**
     * 通过orgid 查询用户
     * @param orgId
     * @return
     */
    List<SysUser>getUsersByOrg(Integer orgId);


    SysUser findUserByAccount(String account);

}

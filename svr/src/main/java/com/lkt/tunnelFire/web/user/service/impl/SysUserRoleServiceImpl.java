package com.lkt.tunnelFire.web.user.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;

import com.lkt.tunnelFire.web.user.entity.SysUserRole;
import com.lkt.tunnelFire.web.user.mapper.SysUserRoleMapper;
import com.lkt.tunnelFire.web.user.service.SysUserRoleService;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import java.util.List;
import java.util.stream.Collectors;

/**
 * <p>
 * 用户角色表关联 服务实现类
 * </p>
 *
 * @author 肖强
 * @since 2022-05-10
 */
@Service
public class SysUserRoleServiceImpl extends ServiceImpl<SysUserRoleMapper, SysUserRole> implements SysUserRoleService {

    @Override
    public void setUserRoles(Integer userId, List<Integer> roleIds) {
        QueryWrapper<SysUserRole>  queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(SysUserRole::getUserId,userId);
        //查询该用户已经有的角色
        List<SysUserRole> ars = this.list(queryWrapper);
        //移除角色
        if(!CollectionUtils.isEmpty(ars)){
            for(SysUserRole ar:ars){
                this.removeById(ar.getId());
            }
        }
        List<SysUserRole> userRoles = roleIds.parallelStream().map(m -> {
            SysUserRole sysUserRole = new SysUserRole();
            sysUserRole.setUserId(userId);
            sysUserRole.setRoleId(m);
            return sysUserRole;
        }).collect(Collectors.toList());

        this.saveBatch(userRoles);

    }

    @Override
    public List<SysUserRole> getUserRoles(Integer userId) {
        QueryWrapper<SysUserRole>  queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(SysUserRole::getUserId,userId);
        //查询该用户已经有的角色
        List<SysUserRole> ars = this.list(queryWrapper);
        return ars;
    }

    @Override
    public void rmUserRoles(Integer userId) {
        QueryWrapper<SysUserRole>  queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(SysUserRole::getUserId,userId);
        this.remove(queryWrapper);
    }
}

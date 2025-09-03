package com.lkt.tunnelFire.web.user.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;

import com.lkt.tunnelFire.web.user.entity.SysRolePermission;
import com.lkt.tunnelFire.web.user.mapper.SysRolePermissionMapper;
import com.lkt.tunnelFire.web.user.service.SysRolePermissionService;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * <p>
 * 服务实现类
 * </p>
 *
 * @author 肖强
 * @since 2022-05-09
 */
@Service
public class SysRolePermissionServiceImpl extends ServiceImpl<SysRolePermissionMapper, SysRolePermission> implements SysRolePermissionService {

    @Override
    public List<SysRolePermission> findByRoleId(Integer roleId) {
        QueryWrapper<SysRolePermission> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(SysRolePermission::getRoleId, roleId);
        List<SysRolePermission> list = this.list(queryWrapper);
        return list;
    }

    @Override
    public void grandPermission(Integer roleId, List<Integer> permissions) {
        List<SysRolePermission> sysRolePermissions = permissions.parallelStream().map(m -> {
            SysRolePermission sysRolePermission = new SysRolePermission();
            sysRolePermission.setRoleId(roleId);
            sysRolePermission.setPermissionId(m);
            return sysRolePermission;
        }).collect(Collectors.toList());
        this.saveBatch(sysRolePermissions);
    }

    @Override
    public List<Integer> selected(Integer roleId) {
        List<Integer> permissionIds = new ArrayList<>();

        List<SysRolePermission> byRoleId = findByRoleId(roleId);
        if (CollectionUtils.isEmpty(byRoleId)) {
            return permissionIds;
        }
        List<Integer> ids = byRoleId.parallelStream().map(SysRolePermission::getPermissionId).collect(Collectors.toList());
        return ids;
    }

    @Override
    public List<SysRolePermission> findByRoleIds(List<Integer> roleIds) {
        QueryWrapper<SysRolePermission> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().in(SysRolePermission::getRoleId, roleIds);
        List<SysRolePermission> list = this.list(queryWrapper);
        return list;
    }
}

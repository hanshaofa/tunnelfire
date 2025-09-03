package com.lkt.tunnelFire.web.user.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.lkt.tunnelFire.common.exception.BizException;
import com.lkt.tunnelFire.common.mybatisplus.XPage;
import com.lkt.tunnelFire.common.satoken.SysTokenUtil;
import com.lkt.tunnelFire.common.utils.BeanHumpUtils;
import com.lkt.tunnelFire.web.common.vo.PageResultVO;
import com.lkt.tunnelFire.web.user.comm.RoleExcEnum;
import com.lkt.tunnelFire.web.user.entity.SysRole;
import com.lkt.tunnelFire.web.user.entity.SysRolePermission;
import com.lkt.tunnelFire.web.user.mapper.SysRoleMapper;
import com.lkt.tunnelFire.web.user.service.SysOrgService;
import com.lkt.tunnelFire.web.user.service.SysRolePermissionService;
import com.lkt.tunnelFire.web.user.service.SysRoleService;
import com.lkt.tunnelFire.web.user.service.SysUserService;
import com.lkt.tunnelFire.web.user.vo.RoleGrandVO;
import com.lkt.tunnelFire.web.user.vo.RoleInfoVO;
import com.lkt.tunnelFire.web.user.vo.RoleListVO;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;
import org.springframework.util.StringUtils;

import java.util.List;
import java.util.stream.Collectors;

/**
 * <p>
 * 角色管理 服务实现类
 * </p>
 *
 * @author 肖强
 * @since 2022-05-09
 */
@Service
public class SysRoleServiceImpl extends ServiceImpl<SysRoleMapper, SysRole> implements SysRoleService {

    @Autowired
    private SysRolePermissionService rolePermissionService;

    @Autowired
    private SysOrgService sysOrgService;


    @Autowired
    private SysUserService sysUserService;

    @Override
    public SysRole add(RoleInfoVO roleInfoVO) {
//        String code = roleInfoVO.getCode();
        String name = roleInfoVO.getName();
        SysRole roleByName = getRoleByName(name);
        if (roleByName != null) {
            throw new BizException(RoleExcEnum.SAME_NAME_EXIST.getWrapper());
        }
//        SysRole roleByCode = getRoleByCode(code);
//        if (roleByCode != null) {
//            throw new BizException(RoleExcEnum.SAME_CODE_EXIST.getWrapper());
//        }
        SysRole sysRole = new SysRole();
        BeanUtils.copyProperties(roleInfoVO, sysRole);
        save(sysRole);
        return sysRole;
    }

    @Override
    public void update(RoleInfoVO roleInfoVO) {
        String name = roleInfoVO.getName();
        //修改同名称校验
        SysRole roleByName = getRoleByName(name);
        if (roleByName != null && !roleInfoVO.getId().equals(roleByName.getId())) {
            throw new BizException(RoleExcEnum.SAME_NAME_EXIST.getWrapper());
        }
        SysRole byId = this.getById(roleInfoVO.getId());
        if (byId != null) {
            BeanUtils.copyProperties(roleInfoVO, byId);
            this.updateById(byId);
        }

    }

    @Override
    public SysRole getRoleByName(String name) {
        QueryWrapper<SysRole> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(SysRole::getName, name);
        SysRole one = this.getOne(queryWrapper);
        return one;
    }

    @Override
    public SysRole getRoleByCode(String code) {
        QueryWrapper<SysRole> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(SysRole::getCode, code);
        SysRole one = this.getOne(queryWrapper);
        return one;
    }

    @Override
    public void delete(Integer id) {
        this.removeById(id);
    }

    @Override
    public PageResultVO<RoleListVO> roleList(String name, Long current, Long pageSize, String order, String column) {
        PageResultVO<RoleListVO> resultVO = new PageResultVO<>();

        //分页参数
        XPage<SysRole> pageParams = new XPage<>(current, pageSize, BeanHumpUtils.camelToUnderline(column),order);
        QueryWrapper<SysRole> sysDictQueryWrapper = new QueryWrapper<>();
        if (!StringUtils.isEmpty(name)) {
            sysDictQueryWrapper.lambda().eq(SysRole::getName, name);
        }
        //获取当前机构用户
        List<Integer> curUseList = sysUserService.getCurUseList(SysTokenUtil.getCurrUser().getOrgId());
        if(!CollectionUtils.isEmpty(curUseList)){
            sysDictQueryWrapper.lambda().in(SysRole::getCreateBy,curUseList);
        }

        Page<SysRole> SysRolePage = this.baseMapper.selectPage(pageParams, sysDictQueryWrapper);
        //执行分页
        List<SysRole> records = SysRolePage.getRecords();


        List<RoleListVO> data = records.parallelStream().map(m -> {
            RoleListVO roleListVO = new RoleListVO();
            BeanUtils.copyProperties(m, roleListVO);
            if (m.getCreateTime() != null) {
                roleListVO.setCreateTime(m.getCreateTime());
            }
            if (m.getUpdateTime() != null) {
                roleListVO.setUpdateTime(m.getUpdateTime());
            }
            roleListVO.setIsPre(false);
            if("admin".equals(m.getCode())){
                roleListVO.setIsPre(true);
            }
            return roleListVO;
        }).collect(Collectors.toList());

        resultVO.setList(data);
        resultVO.setTotal(SysRolePage.getTotal());
        return resultVO;
    }

    @Override
    public void grant(RoleGrandVO roleGrandVO) {
        List<Integer> permissionIds = roleGrandVO.getPermissionIds();
        if (CollectionUtils.isEmpty(permissionIds)) {
            return;
        }
        List<SysRolePermission> permissions = rolePermissionService.findByRoleId(roleGrandVO.getRoleId());
        //先移除
        for (SysRolePermission sysRolePermission : permissions) {
            rolePermissionService.removeById(sysRolePermission);
        }
        rolePermissionService.grandPermission(roleGrandVO.getRoleId(), roleGrandVO.getPermissionIds());
    }

    @Override
    public List<SysRole> getRolesByIds(List<Integer> ids) {
        QueryWrapper<SysRole> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().in(SysRole::getId,ids);
        return this.list(queryWrapper);
    }


}

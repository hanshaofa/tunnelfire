package com.lkt.tunnelFire.web.user.service.impl;


import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.lkt.tunnelFire.common.exception.BizException;
import com.lkt.tunnelFire.common.satoken.SysTokenUtil;
import com.lkt.tunnelFire.web.user.comm.PermissionExcEnum;
import com.lkt.tunnelFire.web.user.comm.UserConstants;
import com.lkt.tunnelFire.web.user.entity.SysPermission;
import com.lkt.tunnelFire.web.user.entity.SysRolePermission;
import com.lkt.tunnelFire.web.user.entity.SysUserRole;
import com.lkt.tunnelFire.web.user.mapper.SysPermissionMapper;
import com.lkt.tunnelFire.web.user.service.SysPermissionService;
import com.lkt.tunnelFire.web.user.service.SysRolePermissionService;
import com.lkt.tunnelFire.web.user.service.SysUserRoleService;
import com.lkt.tunnelFire.web.user.vo.MenuDetailVO;
import com.lkt.tunnelFire.web.user.vo.MenuListVO;
import com.lkt.tunnelFire.web.user.vo.MenuTreeVO;
import com.lkt.tunnelFire.web.user.vo.MenuVO;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;
import org.springframework.util.StringUtils;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * <p>
 * 菜单权限管理 服务实现类
 * </p>
 *
 * @author 肖强
 * @since 2022-04-28
 */
@Service
public class SysPermissionServiceImpl extends ServiceImpl<SysPermissionMapper, SysPermission> implements SysPermissionService {

    @Autowired
    private SysUserRoleService sysUserRoleService;
    @Autowired
    private SysRolePermissionService rolePermissionService;




    @Override
    public void saveSysPermission(MenuVO menuVO) {
        String type = menuVO.getType();
        Integer permissionId = null;
        //一级菜单
        if (UserConstants.LEVEL_1.equals(type)) {
            permissionId = saveSupPermission(menuVO);

        }
        //二级菜单
        if (UserConstants.LEVEL_2.equals(type)) {
            permissionId = saveSubPermission(menuVO);

        }
        //按钮
        if (UserConstants.LEVEL_3.equals(type)) {
            permissionId = saveBtnPermission(menuVO);

        }
        //设置父节点不为叶子节点
        Integer parentId = menuVO.getParentId();
        SysPermission parent = this.getById(parentId);
        if (parent != null) {
            parent.setLeaf(false);
            this.updateById(parent);
        }
        if(permissionId!=null){
            List<Integer>  ids = new ArrayList<>();
            ids.add(permissionId);
            rolePermissionService.grandPermission(1, ids);
        }
    }

    @Override
    public List<MenuTreeVO> listSysPermission() {
        List<MenuTreeVO> treeVOS = new ArrayList<>();

        QueryWrapper<SysPermission> queryWrapper = new QueryWrapper<>();

        queryWrapper.lambda().orderByAsc(SysPermission::getSortNo);




        List<SysPermission> all = this.list(queryWrapper);
        List<MenuTreeVO> allData = all.parallelStream().map(m -> {
            MenuTreeVO menuTreeVO = new MenuTreeVO();
            packageInfo(m,menuTreeVO);
            return menuTreeVO;
        }).collect(Collectors.toList());
        if (CollectionUtils.isEmpty(all)) {
            return treeVOS;
        }
        //找到根据节点
        List<SysPermission> root = all.parallelStream().filter(m -> m.getParentId() == null).collect(Collectors.toList());
        if (CollectionUtils.isEmpty(root)) {
            return treeVOS;
        }
        List<MenuTreeVO> rootTree = root.parallelStream().map(m -> {
            MenuTreeVO menuTreeVO = new MenuTreeVO();
            packageInfo(m,menuTreeVO);
            return menuTreeVO;
        }).collect(Collectors.toList());

        for (MenuTreeVO menuTreeVO : rootTree) {
            List<MenuTreeVO> children = menuChildren(menuTreeVO, allData);
            menuTreeVO.setChildren(children);
            treeVOS.add(menuTreeVO);

        }
        return treeVOS;
    }

    @Override
    public List<MenuTreeVO> listSysPermission2(List<Integer> ids) {
        List<MenuTreeVO> treeVOS = new ArrayList<>();


        List<SysUserRole> userRoles = sysUserRoleService.getUserRoles(SysTokenUtil.getCurrUser().getId());
        List<Integer> roleIds = userRoles.parallelStream().map(SysUserRole::getRoleId).collect(Collectors.toList());
        List<SysRolePermission> permissions = rolePermissionService.findByRoleIds(roleIds);
        List<Integer> permissionIds = permissions.parallelStream().map(SysRolePermission::getPermissionId).collect(Collectors.toList());
        ids.addAll(permissionIds);
        List<SysPermission> all = getPermissionSByIds(permissionIds);


        List<MenuTreeVO> allData = all.parallelStream().map(m -> {
            MenuTreeVO menuTreeVO = new MenuTreeVO();
            packageInfo(m,menuTreeVO);
            return menuTreeVO;
        }).collect(Collectors.toList());
        if (CollectionUtils.isEmpty(all)) {
            return treeVOS;
        }
        //找到根据节点
        List<SysPermission> root = all.parallelStream().filter(m -> m.getParentId() == null).collect(Collectors.toList());
        if (CollectionUtils.isEmpty(root)) {
            return treeVOS;
        }
        List<MenuTreeVO> rootTree = root.parallelStream().map(m -> {
            MenuTreeVO menuTreeVO = new MenuTreeVO();
            packageInfo(m,menuTreeVO);
            return menuTreeVO;
        }).collect(Collectors.toList());

        for (MenuTreeVO menuTreeVO : rootTree) {
            List<MenuTreeVO> children = menuChildren(menuTreeVO, allData);
            menuTreeVO.setChildren(children);
            treeVOS.add(menuTreeVO);

        }
        return treeVOS;
    }

    @Override
    public MenuListVO listMenu() {

        QueryWrapper<SysPermission> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().orderByAsc(SysPermission::getSortNo);
        MenuListVO menuListVO = new MenuListVO();
        List<SysPermission> all = this.list(queryWrapper);
        if(CollectionUtils.isEmpty(all)){
            return menuListVO;
        }
        List<Integer> ids = new ArrayList<>();

        List<MenuTreeVO> treeVOS = listSysPermission2(ids);
        menuListVO.setIds(ids);

        menuListVO.setMenuTree(treeVOS);
        return menuListVO;
    }

    @Override
    public MenuDetailVO sysPermissionDetail(Integer id) {
        MenuDetailVO detailVO = new MenuDetailVO();

        SysPermission currentSysPer = this.getById(id);
        if (currentSysPer != null) {
            BeanUtils.copyProperties(currentSysPer, detailVO);
        }

        return detailVO;
    }

    @Override
    public void del(Integer id) {
        SysPermission byId = this.getById(id);
        if (byId != null) {
            QueryWrapper<SysPermission> queryWrapper = new QueryWrapper<>();
            queryWrapper.lambda().eq(SysPermission::getParentId, byId.getId());
            List<SysPermission> list = this.list(queryWrapper);
            if (!CollectionUtils.isEmpty(list)) {
                throw new BizException(PermissionExcEnum.MENU_CHILDREN_NOT_NULL.getWrapper());
            }
            this.removeById(id);
            SysPermission parent = this.getById(byId.getParentId());
            if(parent!=null) {
                parent.setLeaf(true);
                this.updateById(parent);
            }

        }
    }

    @Override
    public void update(MenuVO menuVO) {
        Integer id = menuVO.getId();
        SysPermission cur = this.getById(id);
        if(cur==null){
            throw new BizException(PermissionExcEnum.MENU_NOT_EXIST_NULL.getWrapper());
        }
        BeanUtils.copyProperties(menuVO, cur);
        this.updateById(cur);
    }

    @Override
    public List<SysPermission> getPermissionSByIds(List<Integer> ids) {
        QueryWrapper<SysPermission> wrapper = new QueryWrapper<>();
        wrapper.lambda().in(SysPermission::getId,ids);
        wrapper.lambda().orderByAsc(SysPermission::getSortNo);
        List<SysPermission> list = this.list(wrapper);
        return list;
    }


    public List<MenuTreeVO> menuChildren(MenuTreeVO parent, List<MenuTreeVO> all) {

        List<MenuTreeVO> children =
                all.parallelStream().filter(
                        m -> parent.getId().equals(m.getParentId())
                ).collect(Collectors.toList());
        if (CollectionUtils.isEmpty(children)) {
            return null;
        } else {
            List<MenuTreeVO> childrenList = parent.getChildren();
            for (MenuTreeVO p : children) {
                if (childrenList == null) {
                    childrenList = new ArrayList<>();
                    parent.setChildren(childrenList);
                }
                childrenList.add(p);
                menuChildren(p, all);
            }
        }

        return children;
    }


    private Integer saveSupPermission(MenuVO menuVO) {
        //菜单路径不能为空
        String path = menuVO.getPath();
        if (StringUtils.isEmpty(path)) {
            throw new BizException(PermissionExcEnum.MENU_PATH_IS_NULL.getWrapper());
        }
        //前端组件不能为空
        String component = menuVO.getComponent();
        if (StringUtils.isEmpty(component)) {
            throw new BizException(PermissionExcEnum.MENU_COMPONENT_IS_NULL.getWrapper());
        }
        SysPermission sysPermission = new SysPermission();
        BeanUtils.copyProperties(menuVO, sysPermission);

        this.save(sysPermission);
        return sysPermission.getId();

    }

    private Integer saveSubPermission(MenuVO menuVO) {
        //菜单路径不能为空
        String path = menuVO.getPath();
        if (StringUtils.isEmpty(path)) {
            throw new BizException(PermissionExcEnum.MENU_PATH_IS_NULL.getWrapper());
        }
        //上级菜单不能为空
        Integer parentId = menuVO.getParentId();
        if (parentId == null) {
            throw new BizException(PermissionExcEnum.MENU_PARENT_IS_NULL.getWrapper());
        }
        //前端组件不能为空
        String component = menuVO.getComponent();
        if (StringUtils.isEmpty(component)) {
            throw new BizException(PermissionExcEnum.MENU_COMPONENT_IS_NULL.getWrapper());
        }
        SysPermission sysPermission = new SysPermission();
        BeanUtils.copyProperties(menuVO, sysPermission);

        this.save(sysPermission);

        return sysPermission.getId();
    }

    private Integer saveBtnPermission(MenuVO menuVO) {


        //上级菜单不能为空
        Integer parentId = menuVO.getParentId();
        if (parentId == null) {
            throw new BizException(PermissionExcEnum.MENU_PARENT_IS_NULL.getWrapper());
        }

        SysPermission sysPermission = new SysPermission();
        BeanUtils.copyProperties(menuVO, sysPermission);

        this.save(sysPermission);
        return sysPermission.getId();
    }

    private MenuTreeVO packageInfo(SysPermission permission,MenuTreeVO menuTreeVO){
        BeanUtils.copyProperties(permission,menuTreeVO);
        menuTreeVO.setValue(permission.getId());
        menuTreeVO.setTitle(permission.getName());
        menuTreeVO.setKey(permission.getId());
        return menuTreeVO;
    }
}

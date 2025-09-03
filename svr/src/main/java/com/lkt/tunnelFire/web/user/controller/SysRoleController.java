package com.lkt.tunnelFire.web.user.controller;


import com.lkt.tunnelFire.common.constant.ResultConstants;
import com.lkt.tunnelFire.web.common.vo.PageResultVO;
import com.lkt.tunnelFire.web.syslog.annotation.Log;
import com.lkt.tunnelFire.web.syslog.enums.ModuleEnum;
import com.lkt.tunnelFire.web.user.entity.SysRole;
import com.lkt.tunnelFire.web.user.service.SysRolePermissionService;
import com.lkt.tunnelFire.web.user.service.SysRoleService;
import com.lkt.tunnelFire.web.user.vo.RoleGrandVO;
import com.lkt.tunnelFire.web.user.vo.RoleInfoVO;
import com.lkt.tunnelFire.web.user.vo.RoleListVO;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * <p>
 * 角色管理 前端控制器
 * </p>
 *
 * @author 肖强
 * @since 2022-05-09
 */
@Api(tags = "角色管理")
@Slf4j

@RestController
@RequestMapping("/role")
public class SysRoleController {

    @Autowired
    private SysRoleService sysRoleService;

    @Autowired
    private SysRolePermissionService sysRolePermissionService;

    /**
     * 新增角色
     */
    @Log(module = ModuleEnum.SYS_SETTING, type = "新增角色", desc = "新增角色")
    @ApiOperation(value = "新增角色", notes = "新增角色接口")
    @PostMapping("/add")
    public SysRole add(@Validated @RequestBody RoleInfoVO roleInfoVO) {
        return sysRoleService.add(roleInfoVO);
    }

    /**
     * 修改角色
     */
    @Log(module = ModuleEnum.SYS_SETTING, type = "修改角色", desc = "修改角色")
    @ApiOperation(value = "修改角色", notes = "修改角色接口")
    @PutMapping("/update")
    public String update(@Validated @RequestBody RoleInfoVO roleInfoVO) {
        sysRoleService.update(roleInfoVO);
        return ResultConstants.SUCCESS;
    }

    /**
     * 删除角色
     */
    @Log(module = ModuleEnum.SYS_SETTING, type = "删除角色", desc = "删除角色")
    @ApiOperation(value = "删除角色", notes = "删除角色接口")
    @DeleteMapping("/del/{id}")
    public String del(@PathVariable("id") Integer id) {
        sysRoleService.removeById(id);
        return ResultConstants.SUCCESS;
    }

    /**
     * 角色详情
     */
    @ApiOperation(value = "角色详情", notes = "角色详情接口")
    @GetMapping("/detail/{id}")
    public RoleInfoVO detail(@PathVariable("id") Integer id) {
        RoleInfoVO roleInfoVO = new RoleInfoVO();
        SysRole byId = sysRoleService.getById(id);
        if (byId != null) {
            BeanUtils.copyProperties(byId, roleInfoVO);
        }
        return roleInfoVO;
    }

    /**
     * 角色列表
     */
    @ApiOperation(value = "角色列表")
    @GetMapping("/list/{current}/{pageSize}")
    public PageResultVO<RoleListVO> getItemListByDictId(
            @PathVariable("current") Long current,
            @PathVariable("pageSize") Long pageSize,
            String name,
            String order,
            String column) {
        return sysRoleService.roleList(name, current, pageSize, order, column);
    }

    /**
     * 角色授权
     */
    @Log(module = ModuleEnum.SYS_SETTING, type = "角色授权", desc = "角色授权")
    @ApiOperation(value = "角色授权", notes = "角色授权接口")
    @PostMapping("/grand")
    public String grant(@RequestBody RoleGrandVO roleGrandVO) {
        sysRoleService.grant(roleGrandVO);
        return ResultConstants.SUCCESS;
    }

    /**
     * 角色选中的权限
     */
    @ApiOperation(value = "使用角色id查询角色已有的权限", notes = "角色选中的权限查询接口")
    @GetMapping("/selected/{id}")
    public List<Integer> selected(@PathVariable("id") Integer id) {
        return sysRolePermissionService.selected(id);
    }
}


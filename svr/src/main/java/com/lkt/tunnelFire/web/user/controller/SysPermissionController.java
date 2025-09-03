package com.lkt.tunnelFire.web.user.controller;


import com.lkt.tunnelFire.common.constant.ResultConstants;
import com.lkt.tunnelFire.web.syslog.annotation.Log;
import com.lkt.tunnelFire.web.syslog.enums.ModuleEnum;
import com.lkt.tunnelFire.web.user.service.SysPermissionService;
import com.lkt.tunnelFire.web.user.vo.MenuDetailVO;
import com.lkt.tunnelFire.web.user.vo.MenuListVO;
import com.lkt.tunnelFire.web.user.vo.MenuTreeVO;
import com.lkt.tunnelFire.web.user.vo.MenuVO;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * <p>
 * 菜单权限管理 前端控制器
 * </p>
 *
 * @author 肖强
 * @since 2022-04-28
 */
@Api(tags = "菜单管理")
@Slf4j
@RestController
@RequestMapping("/menu")
public class SysPermissionController {
    @Autowired
    private SysPermissionService sysPermissionService;

    /**
     * 新增菜单
     */
    @Log(module = ModuleEnum.SYS_SETTING, type = "新增菜单", desc = "新增菜单")
    @ApiOperation(value = "添加菜单", notes = "添加菜单接口")
    @PostMapping("/add")
    public String add(@Validated @RequestBody MenuVO menuVO) {
        sysPermissionService.saveSysPermission(menuVO);
        return ResultConstants.SUCCESS;
    }


    /**
     * 菜单列表
     */
    @ApiOperation(value = "菜单列表", notes = "查询菜单列表")
    @GetMapping("/list")
    public List<MenuTreeVO> list() {
        return sysPermissionService.listSysPermission();

    }
    /**
     * 菜单信息
     */
    @ApiOperation(value = "菜单信息", notes = "菜单信息接口")
    @GetMapping("/menus")
    public MenuListVO menus() {
        return sysPermissionService.listMenu();

    }
    /**
     * 菜单详情
     */
    @ApiOperation(value = "菜单详情", notes = "查询菜单列表")
    @GetMapping("/detail/{id}")
    public MenuDetailVO detail(@PathVariable("id") Integer id) {
        return sysPermissionService.sysPermissionDetail(id);

    }


    /**
     * 删除菜单
     */
    @Log(module = ModuleEnum.SYS_SETTING, type = "删除菜单", desc = "删除菜单")
    @ApiOperation(value = "删除菜单", notes = "删除菜单")
    @DeleteMapping("/del/{id}")
    public String del(@PathVariable("id") Integer id) {
        sysPermissionService.del(id);
        return ResultConstants.SUCCESS;
    }

    /**
     * 保存菜单
     */
    @Log(module = ModuleEnum.SYS_SETTING, type = "修改菜单", desc = "修改菜单")
    @ApiOperation(value = "修改菜单", notes = "修改菜单")
    @PutMapping("/update")
    public String update(@Validated @RequestBody MenuVO menuVO) {
        sysPermissionService.update(menuVO);
        return ResultConstants.SUCCESS;
    }
}


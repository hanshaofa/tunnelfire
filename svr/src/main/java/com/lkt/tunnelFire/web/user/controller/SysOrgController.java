package com.lkt.tunnelFire.web.user.controller;


import com.lkt.tunnelFire.common.constant.ResultConstants;
import com.lkt.tunnelFire.common.satoken.SysTokenUtil;
import com.lkt.tunnelFire.web.syslog.annotation.Log;
import com.lkt.tunnelFire.web.syslog.enums.ModuleEnum;
import com.lkt.tunnelFire.web.user.entity.SysOrg;
import com.lkt.tunnelFire.web.user.entity.SysUser;
import com.lkt.tunnelFire.web.user.service.SysOrgService;
import com.lkt.tunnelFire.web.user.service.SysUserService;
import com.lkt.tunnelFire.web.user.vo.OrgDataVO;
import com.lkt.tunnelFire.web.user.vo.OrgInfoVO;
import com.lkt.tunnelFire.web.user.vo.OrgTreeVO;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * <p>
 * 机构管理 前端控制器
 * </p>
 *
 * @author 肖强
 * @since 2022-05-09
 */
@Api(tags = "机构管理")
@Slf4j
@RequestMapping("/org")
@RestController
public class SysOrgController {

    @Autowired
    private SysOrgService sysOrgService;

    @Autowired
    private SysUserService userService;

    /**
     * 新增机构
     */
    @Log(module = ModuleEnum.SYS_SETTING, type = "新增机构", desc = "新增机构")
    @ApiOperation(value = "新增机构", notes = "新增机构接口")
    @PostMapping("/add")
    public String add(@Validated @RequestBody OrgInfoVO orgInfoVO) {
        sysOrgService.addOrg(orgInfoVO);
        return ResultConstants.SUCCESS;
    }

    /**
     * 修改机构
     */
    @Log(module = ModuleEnum.SYS_SETTING, type = "修改机构", desc = "修改机构")
    @ApiOperation(value = "修改机构", notes = "修改机构接口")
    @PutMapping("/update")
    public String update(@Validated @RequestBody OrgInfoVO orgInfoVO) {
        sysOrgService.updateOrg(orgInfoVO);
        return ResultConstants.SUCCESS;
    }

    /**
     * 删除机构
     */
    @Log(module = ModuleEnum.SYS_SETTING, type = "删除机构", desc = "删除机构")
    @ApiOperation(value = "删除机构", notes = "删除机构接口")
    @DeleteMapping("/del/{id}")
    public String del(@PathVariable("id") Integer id) {
        sysOrgService.deleteOrg(id);
        return ResultConstants.SUCCESS;
    }

    /**
     * 机构详情
     */
    @ApiOperation(value = "机构详情", notes = "删除机构接口")
    @GetMapping("/detail/{id}")
    public OrgInfoVO detail(@PathVariable("id") Integer id) {
        OrgInfoVO orgInfoVO = sysOrgService.orgDetail(id);
        return orgInfoVO;
    }

    /**
     * 机构列表
     */
    @ApiOperation(value = "机构列表", notes = "机构列表接口")
    @GetMapping("/list")
    public OrgDataVO list() {
        return sysOrgService.orgList();
    }
    /**
     * 全机构列表
     */
    @ApiOperation(value = "全机构列(树)表", notes = "全机构列表")
    @GetMapping("/all/list")
    public OrgDataVO allList() {
        return sysOrgService.orgAllList();
    }

    /**
     * 搜索机构列表
     */
    @ApiOperation(value = "搜索机构列表", notes = "机构列表接口")
    @GetMapping("/searchList")
    public List<OrgTreeVO> searchList(String name) {
        return sysOrgService.searchList(name);
    }

    /**
     * 获取当前用户的本级机构以及下一级机构
     */
    @ApiOperation(value = "获取当前用户的本级机构以及下一级机构", notes = "获取当前用户的本级机构以及下一级机构")
    @GetMapping("/getCurAndNext")
    public List<OrgInfoVO> getCurAndNext() {
        return sysOrgService.getCurAndNext();
    }


    /**
     * 获取所有org
     */
    @ApiOperation(value = "获取所有org", notes = "获取所有org")
    @GetMapping("/getAllOrg")
    public List<OrgInfoVO> getAllOrg() {
        return sysOrgService.getAllOrg();
    }

    /**
     * 获取当前用户的本级机构以及下级机构
     */
    @ApiOperation(value = "获取当前用户的本级机构以及下级机构", notes = "获取当前用户的本级机构以及下级机构")
    @GetMapping("/getCurAndNextAll")
    public List<SysOrg> getCurAndNextAll() {
        SysUser currUser = userService.getById(1);
        return sysOrgService.getCurAndNextAll(currUser.getOrgId());
    }
}


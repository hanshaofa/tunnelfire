package com.lkt.tunnelFire.web.dict.controller;


import com.lkt.tunnelFire.common.constant.ResultConstants;
import com.lkt.tunnelFire.web.dict.service.SysDictTreeService;
import com.lkt.tunnelFire.web.dict.vo.DictTreeVO;
import com.lkt.tunnelFire.web.syslog.annotation.Log;
import com.lkt.tunnelFire.web.syslog.enums.ModuleEnum;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * <p>
 * 分类字典前端控制器
 * </p>
 *
 * @author 肖强
 * @since 2022-05-18
 */
@Slf4j
@Api(tags = "分类字典")
@Validated
@RestController
@RequestMapping("/classDict")
public class SysDictTreeController {
    @Autowired
    private SysDictTreeService dictTreeService;

    /**
     * 新增数据字典
     */
    @Log(module = ModuleEnum.SYS_SETTING, type = "新增分类数据字典", desc = "新增分类数据字典")
    @ApiOperation(value = "新增数据字典")
    @PostMapping("/save")
    public String save(@Validated @RequestBody DictTreeVO dictTreeVO) {

        dictTreeService.addDictItem(dictTreeVO);
        return ResultConstants.SUCCESS;
    }

    /**
     * 数据字典详情
     */
    @ApiOperation(value = "数据字典详情")
    @GetMapping("/detail/{id}")
    public DictTreeVO save(@PathVariable("id") Integer id) {
        return dictTreeService.detail(id);
    }

    /**
     * 修改数据字典
     */
    @Log(module = ModuleEnum.SYS_SETTING, type = "修改分类数据字典", desc = "修改分类数据字典")
    @ApiOperation(value = "修改数据字典")
    @PutMapping("/update")
    public String update(@Validated @RequestBody DictTreeVO dictTreeVO) {

        dictTreeService.updateDictItem(dictTreeVO);
        return ResultConstants.SUCCESS;
    }

    /**
     * 数据字典列表
     */
    @ApiOperation(value = "数据字典列表")
    @GetMapping("/list")
    public List<DictTreeVO> list() {
        return dictTreeService.listDict();
    }

    /**
     * 根据code查询所子字典
     */
    @ApiOperation(value = "根据code查询所子字典")
    @GetMapping("/list/{code}")
    public DictTreeVO listByCode(@PathVariable("code") String code) {
        return dictTreeService.listDictByCode(code);
    }

    /**
     * 根据id删除字典
     */
    @Log(module = ModuleEnum.SYS_SETTING, type = "删除分类数据字典", desc = "删除分类数据字典")
    @ApiOperation(value = "根据id删除字典")
    @DeleteMapping("/delete/{id}")
    public String delete(@PathVariable("id") Integer id) {
        dictTreeService.deleteDict(id);
        return ResultConstants.SUCCESS;
    }
}


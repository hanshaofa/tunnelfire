package com.lkt.tunnelFire.web.plc.controller;


import com.lkt.tunnelFire.common.constant.ResultConstants;
import com.lkt.tunnelFire.web.common.vo.PageResultVO;
import com.lkt.tunnelFire.web.plc.entity.PlcModel;
import com.lkt.tunnelFire.web.plc.service.PlcModelService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.io.Serializable;
import java.util.List;


/**
 * plc模型表(PlcModel)表控制层
 *
 * @author makejava
 * @since 2024-08-19 11:21:59
 */
@Slf4j
@Api(tags = "plc模型管理api")
@RestController
@RequestMapping("/plcModel")
public class PlcModelController {
    /**
     * 服务对象
     */
    @Resource
    private PlcModelService plcModelService;

    /**
     * 分页查询所有数据
     * @param current
     * @param pageSize
     * @return
     */
    @ApiOperation(value = "分页查询所有数据")
    @GetMapping(value = "/queryByPage/{current}/{pageSize}")
    public PageResultVO<PlcModel> queryByPage(@PathVariable("current") Long current,
                                              @PathVariable("pageSize") Long pageSize,
                                              String plcName,
                                              String plcType,
                                              String status) {
        return this.plcModelService.queryByPage(current, pageSize,plcName,plcType,status);
    }

    /**
     * 通过主键查询单条数据
     *
     * @param id 主键
     * @return 单条数据
     */
    @ApiOperation(value = "通过主键查询单条数据")
    @GetMapping("/getById/{id}")
    public PlcModel selectOne(@PathVariable Serializable id) {
        return this.plcModelService.getById(id);
    }

    /**
     * 新增数据
     *
     * @param plcModel 实体对象
     * @return 新增结果
     */
    @ApiOperation(value = "新增数据")
    @PostMapping("/insert")
    public String insert(@RequestBody PlcModel plcModel) {
        this.plcModelService.save(plcModel);
        return ResultConstants.SUCCESS;
    }

    /**
     * 修改数据
     *
     * @param plcModel 实体对象
     * @return 修改结果
     */
    @ApiOperation(value = "主键 修改数据")
    @PutMapping(value = "/update")
    public String update(@RequestBody PlcModel plcModel) {
        this.plcModelService.updateById(plcModel);
        return ResultConstants.SUCCESS;
    }

    /**
     * 删除数据
     *
     * @param id 主键结合
     * @return 删除结果
     */
    @ApiOperation(value = "主键删除数据")
    @DeleteMapping("/deleteById/{id}")
    public String delete(@PathVariable("id") String id) {
        this.plcModelService.removeById(id);
        return ResultConstants.SUCCESS;
    }

    /**
     * 删除数据
     *
     * @param idList 主键结合
     * @return 删除结果
     */
    @ApiOperation(value = "主键批量删除数据")
    @DeleteMapping("/deleteBatch")
    public String deleteBatch(@RequestParam("idList") List<Long> idList) {
        this.plcModelService.removeByIds(idList);
        return ResultConstants.SUCCESS;
    }
}


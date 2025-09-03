package com.lkt.tunnelFire.web.plc.controller;


import com.lkt.tunnelFire.common.constant.ResultConstants;
import com.lkt.tunnelFire.web.common.vo.PageResultVO;
import com.lkt.tunnelFire.web.plc.entity.PlcModelConf;
import com.lkt.tunnelFire.web.plc.service.PlcModelConfService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.io.Serializable;
import java.util.List;


/**
 * plc模型配置表(PlcModelConf)表控制层
 *
 * @author makejava
 * @since 2024-08-19 11:21:59
 */
@Slf4j
@Api(tags = "plc模型配置管理")
@RestController
@RequestMapping("/plcModelConf")
public class PlcModelConfController {
    /**
     * 服务对象
     */
    @Resource
    private PlcModelConfService plcModelConfService;

    /**
     * 分页查询所有数据
     * @param current
     * @param pageSize
     * @return
     */
    @ApiOperation(value = "分页查询所有数据")
    @GetMapping(value = "/queryByPage/{current}/{pageSize}")
    public PageResultVO<PlcModelConf> queryByPage(@PathVariable("current") Long current,
                                                  @PathVariable("pageSize") Long pageSize,
                                                  Integer modelId,
                                                  String s7Address,
                                                  String dataName,
                                                  String dataType) {
        return this.plcModelConfService.queryByPage(current, pageSize,modelId,s7Address,dataName,dataType);
    }

    /**
     * 通过主键查询单条数据
     *
     * @param id 主键
     * @return 单条数据
     */
    @ApiOperation(value = "通过主键查询单条数据")
    @GetMapping("/getById/{id}")
    public PlcModelConf selectOne(@PathVariable Serializable id) {
        return this.plcModelConfService.getById(id);
    }

    /**
     * 新增数据
     *
     * @param plcModelConf 实体对象
     * @return 新增结果
     */
    @ApiOperation(value = "新增数据")
    @PostMapping("/insert")
    public String insert(@RequestBody PlcModelConf plcModelConf) {
        this.plcModelConfService.save(plcModelConf);
        return ResultConstants.SUCCESS;
    }

    /**
     * 修改数据
     *
     * @param plcModelConf 实体对象
     * @return 修改结果
     */
    @ApiOperation(value = "主键 修改数据")
    @PutMapping(value = "/update")
    public String update(@RequestBody PlcModelConf plcModelConf) {
        this.plcModelConfService.updateById(plcModelConf);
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
        this.plcModelConfService.removeById(id);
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
        this.plcModelConfService.removeByIds(idList);
        return ResultConstants.SUCCESS;
    }
}


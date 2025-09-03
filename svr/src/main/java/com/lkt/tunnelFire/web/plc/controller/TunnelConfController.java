package com.lkt.tunnelFire.web.plc.controller;


import com.lkt.tunnelFire.common.constant.ResultConstants;
import com.lkt.tunnelFire.web.Scheduled.DynamicScheduler;
import com.lkt.tunnelFire.web.common.vo.PageResultVO;
import com.lkt.tunnelFire.web.plc.entity.TunnelConf;
import com.lkt.tunnelFire.web.plc.service.TunnelConfService;
import com.lkt.tunnelFire.web.plc.vo.TunnelConfVO;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.quartz.SchedulerException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.io.Serializable;
import java.util.List;


/**
 * 隧道配置表(TunnelConf)表控制层
 *
 * @author makejava
 * @since 2024-08-19 11:21:59
 */
@Slf4j
@Api(tags = "隧道场景管理")
@RestController
@RequestMapping("/tunnelConf")
public class TunnelConfController {
    /**
     * 服务对象
     */
    @Resource
    private TunnelConfService tunnelConfService;

    @Autowired
    private DynamicScheduler dynamicScheduler;

    /**
     * 分页查询所有数据
     *
     * @param current
     * @param pageSize
     * @return
     */
    @ApiOperation(value = "分页查询所有数据")
    @GetMapping(value = "/queryByPage/{current}/{pageSize}")
    public PageResultVO<TunnelConfVO> queryByPage(@PathVariable("current") Long current,
                                                  @PathVariable("pageSize") Long pageSize,
                                                  String tunnelName,
                                                  Integer tunnelId,
                                                  Integer modelId,
                                                  String plcIp,
                                                  String plcPort) {
        return this.tunnelConfService.queryByPage(current, pageSize, tunnelName, tunnelId, modelId, plcIp, plcPort);
    }

    /**
     * 通过主键查询单条数据
     *
     * @param id 主键
     * @return 单条数据
     */
    @ApiOperation(value = "通过主键查询单条数据")
    @GetMapping("/getById/{id}")
    public TunnelConf selectOne(@PathVariable Serializable id) {
        return this.tunnelConfService.getById(id);
    }

    /**
     * 新增数据
     *
     * @param tunnelConf 实体对象
     * @return 新增结果
     */
    @ApiOperation(value = "新增数据")
    @PostMapping("/insert")
    public String insert(@RequestBody TunnelConf tunnelConf) {
        this.tunnelConfService.save(tunnelConf);
        addOrUpdateJob(tunnelConf);
        return ResultConstants.SUCCESS;
    }

    /**
     * 修改数据
     *
     * @param tunnelConf 实体对象
     * @return 修改结果
     */
    @ApiOperation(value = "主键 修改数据")
    @PutMapping(value = "/update")
    public String update(@RequestBody TunnelConf tunnelConf) {
        this.tunnelConfService.updateById(tunnelConf);
        addOrUpdateJob(tunnelConf);
        return ResultConstants.SUCCESS;
    }

    /**
     * 更新定时任务
     *
     * @param tunnelConf
     */
    private void addOrUpdateJob(TunnelConf tunnelConf) {
        String cronExpression = "0/10 * * ? * *";
        String type = getType(tunnelConf.getModelId());
        String jobName = type + "_" + tunnelConf.getPlcIp();
        try {
            dynamicScheduler.createOrUpdateJob(jobName, cronExpression);
        } catch (SchedulerException e) {
            log.error("定时任务更新失败", e);
        }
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
        // 删除定时任务
        deleteJob(id);
        this.tunnelConfService.removeById(id);
        return ResultConstants.SUCCESS;
    }

    /**
     * 删除任务
     *
     * @param tunnelConfId
     */
    private void deleteJob(Serializable tunnelConfId) {
        TunnelConf tunnelConf = tunnelConfService.getById(tunnelConfId);
        Integer modelId = tunnelConf.getModelId();
        String type = getType(modelId);
        String jobName = type + "_" + tunnelConf.getPlcIp();
        dynamicScheduler.stopJob(jobName);
    }

    private static String getType(Integer modelId) {
        String type;
        switch (modelId) {
            case 1:
                type = "A";
                break;
            case 2:
                type = "B";
                break;
            default:
                type = "C";
                break;
        }
        return type;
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
        this.tunnelConfService.removeByIds(idList);
        idList.forEach(
                id -> deleteJob(id)
        );
        return ResultConstants.SUCCESS;
    }
}


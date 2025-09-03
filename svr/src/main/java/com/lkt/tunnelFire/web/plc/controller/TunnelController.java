package com.lkt.tunnelFire.web.plc.controller;

import com.lkt.tunnelFire.common.constant.ResultConstants;
import com.lkt.tunnelFire.web.common.vo.PageResultVO;
import com.lkt.tunnelFire.web.plc.entity.Tunnel;
import com.lkt.tunnelFire.web.plc.entity.TunnelConf;
import com.lkt.tunnelFire.web.plc.plcBean.DeepWellBean;
import com.lkt.tunnelFire.web.plc.plcBean.MainBean;
import com.lkt.tunnelFire.web.plc.service.TunnelService;
import com.lkt.tunnelFire.web.plc.util.DeepWellConvertUtil;
import com.lkt.tunnelFire.web.plc.util.MainConvertUtil;
import com.lkt.tunnelFire.web.plc.vo.DeepWellVO;
import com.lkt.tunnelFire.web.plc.vo.MainPumpVO;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.io.Serializable;
import java.util.List;

@Slf4j
@Api(tags = "隧道管理")
@RestController
@RequestMapping("/tunnel")
public class TunnelController {

    @Autowired
    private TunnelService tunnelService;

    @ApiOperation(value = "新增数据")
    @PostMapping("/insert")
    public String insert(@RequestBody Tunnel tunnel) {
        tunnelService.save(tunnel);
        return ResultConstants.SUCCESS;
    }

    @ApiOperation(value = "修改数据")
    @PutMapping("/update")
    public String update(@RequestBody Tunnel tunnel) {
        tunnelService.updateById(tunnel);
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
    public String delete(@PathVariable("id") Integer id) {
        this.tunnelService.removeById(id);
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
        this.tunnelService.removeByIds(idList);
        return ResultConstants.SUCCESS;
    }

    /**
     * 通过主键查询单条数据
     *
     * @param id 主键
     * @return 单条数据
     */
    @ApiOperation(value = "通过主键查询单条数据")
    @GetMapping("/getById/{id}")
    public Tunnel selectOne(@PathVariable Serializable id) {
        return this.tunnelService.getById(id);
    }

    /**
     * 分页查询所有数据
     * @param current
     * @param pageSize
     * @return
     */
    @ApiOperation(value = "分页查询所有数据")
    @GetMapping(value = "/queryByPage/{current}/{pageSize}")
    public PageResultVO<Tunnel> queryByPage(@PathVariable("current") Long current,
                                                @PathVariable("pageSize") Long pageSize,
                                                String name) {
        return this.tunnelService.queryByPage(current, pageSize,name);
    }

    @ApiOperation(value = "查询所有数据")
    @GetMapping(value = "/all")
    public List<Tunnel> all() {
        return this.tunnelService.list();
    }

}

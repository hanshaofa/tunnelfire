package com.lkt.tunnelFire.web.plc.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.lkt.tunnelFire.web.common.vo.PageResultVO;
import com.lkt.tunnelFire.web.plc.entity.TunnelConf;
import com.lkt.tunnelFire.web.plc.mapper.PlcModelConfMapper;
import com.lkt.tunnelFire.web.plc.entity.PlcModelConf;
import com.lkt.tunnelFire.web.plc.service.PlcModelConfService;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

/**
 * plc模型配置表(PlcModelConf)表服务实现类
 *
 * @author makejava
 * @since 2024-08-19 11:21:59
 */
@Service("plcModelConfService")
public class PlcModelConfServiceImpl extends ServiceImpl<PlcModelConfMapper, PlcModelConf> implements PlcModelConfService {

    @Override
    public PageResultVO<PlcModelConf> queryByPage(Long current, Long pageSize,Integer modelId,String s7Address,
                                                  String dataName,
                                                  String dataType) {
        PageResultVO<PlcModelConf> resultVO = new PageResultVO<>();
        Page<PlcModelConf> page = new Page<>(current, pageSize);
        LambdaQueryWrapper<PlcModelConf> wrapper = new QueryWrapper<PlcModelConf>().lambda()
                .eq(!StringUtils.isEmpty(modelId),PlcModelConf::getModelId, modelId)
                .like(!StringUtils.isEmpty(s7Address),PlcModelConf::getS7Address, s7Address)
                .like(!StringUtils.isEmpty(dataName),PlcModelConf::getDataName, dataName)
                .eq(!StringUtils.isEmpty(dataType),PlcModelConf::getDataType, dataType);
        Page<PlcModelConf> PlcModelConfPage = this.baseMapper.selectPage(page, wrapper);
        resultVO.setList(PlcModelConfPage.getRecords());
        resultVO.setTotal(PlcModelConfPage.getTotal());
        return resultVO;
    }
}


package com.lkt.tunnelFire.web.plc.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.lkt.tunnelFire.web.common.vo.PageResultVO;
import com.lkt.tunnelFire.web.plc.entity.PlcModelConf;
import com.lkt.tunnelFire.web.plc.mapper.PlcModelMapper;
import com.lkt.tunnelFire.web.plc.entity.PlcModel;
import com.lkt.tunnelFire.web.plc.service.PlcModelService;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

/**
 * plc模型表(PlcModel)表服务实现类
 *
 * @author makejava
 * @since 2024-08-19 11:21:59
 */
@Service("plcModelService")
public class PlcModelServiceImpl extends ServiceImpl<PlcModelMapper, PlcModel> implements PlcModelService {
    @Override
    public PageResultVO<PlcModel> queryByPage(Long current, Long pageSize,String plcName,
                                              String plcType,
                                              String status) {
        PageResultVO<PlcModel> resultVO = new PageResultVO<>();
        Page<PlcModel> page = new Page<>(current, pageSize);
        LambdaQueryWrapper<PlcModel> wrapper = new QueryWrapper<PlcModel>().lambda().like(!StringUtils.isEmpty(plcName), PlcModel::getPlcName, plcName)
                .eq(!StringUtils.isEmpty(plcType), PlcModel::getPlcType, plcType)
                .eq(!StringUtils.isEmpty(status), PlcModel::getStatus, status);
        Page<PlcModel> PlcModelPage = this.baseMapper.selectPage(page, wrapper);
        resultVO.setList(PlcModelPage.getRecords());
        resultVO.setTotal(PlcModelPage.getTotal());
        return resultVO;
    }
}


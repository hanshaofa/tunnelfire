package com.lkt.tunnelFire.web.plc.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.lkt.tunnelFire.web.common.vo.PageResultVO;
import com.lkt.tunnelFire.web.plc.entity.PlcModel;
import com.lkt.tunnelFire.web.plc.entity.TunnelConf;
import com.lkt.tunnelFire.web.plc.mapper.TunnelConfMapper;
import com.lkt.tunnelFire.web.plc.service.PlcModelService;
import com.lkt.tunnelFire.web.plc.service.TunnelConfService;
import com.lkt.tunnelFire.web.plc.vo.TunnelConfVO;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.util.ArrayList;
import java.util.List;

/**
 * 隧道配置表(TunnelConf)表服务实现类
 *
 * @author makejava
 * @since 2024-08-19 11:21:59
 */
@Service("tunnelConfService")
public class TunnelConfServiceImpl extends ServiceImpl<TunnelConfMapper, TunnelConf> implements TunnelConfService {

    @Autowired
    private PlcModelService plcModelService;


    @Override
    public PageResultVO<TunnelConfVO> queryByPage(Long current, Long pageSize,
                                                  String tunnelName,
                                                  Integer tunnelId,
                                                  Integer modelId,
                                                  String plcIp,
                                                  String plcPort) {
        PageResultVO<TunnelConfVO> resultVO = new PageResultVO<>();
        Page<TunnelConf> page = new Page<>(current, pageSize);
        LambdaQueryWrapper<TunnelConf> wrapper = new QueryWrapper<TunnelConf>().lambda()
                .like(!StringUtils.isEmpty(tunnelName), TunnelConf::getTunnelName, tunnelName)
                .eq(modelId != null, TunnelConf::getModelId, modelId)
                .eq(tunnelId != null, TunnelConf::getTunnelId, tunnelId)
                .like(!StringUtils.isEmpty(plcIp), TunnelConf::getPlcIp, plcIp)
                .like(!StringUtils.isEmpty(plcPort), TunnelConf::getPlcPort, plcPort);
        Page<TunnelConf> tunnelConfPage = this.baseMapper.selectPage(page, wrapper);
        List<TunnelConf> records = tunnelConfPage.getRecords();
        List<TunnelConfVO> list = new ArrayList<>();
        for (TunnelConf record : records) {
            TunnelConfVO tunnelConfVO = new TunnelConfVO();
            BeanUtils.copyProperties(record, tunnelConfVO);
            PlcModel plc = plcModelService.getById(record.getModelId());
            tunnelConfVO.setPlcName(plc.getPlcName());
            tunnelConfVO.setPlcType(plc.getPlcType());
            list.add(tunnelConfVO);
        }
        resultVO.setList(list);
        resultVO.setTotal(tunnelConfPage.getTotal());
        return resultVO;
    }

    /**
     * @param tunnelId
     */
    @Override
    public List<TunnelConf> listByTunnelId(String tunnelId) {
        return this.list(new LambdaQueryWrapper<TunnelConf>().eq(tunnelId != null, TunnelConf::getTunnelId, tunnelId));
    }
}


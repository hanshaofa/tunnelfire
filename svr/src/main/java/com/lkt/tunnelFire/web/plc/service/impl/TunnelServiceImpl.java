package com.lkt.tunnelFire.web.plc.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.lkt.tunnelFire.web.common.vo.PageResultVO;
import com.lkt.tunnelFire.web.plc.entity.Tunnel;
import com.lkt.tunnelFire.web.plc.entity.TunnelConf;
import com.lkt.tunnelFire.web.plc.mapper.TunnelMapper;
import com.lkt.tunnelFire.web.plc.service.TunnelService;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

@Service("tunnelService")
public class TunnelServiceImpl extends ServiceImpl<TunnelMapper, Tunnel> implements TunnelService {
    @Override
    public PageResultVO<Tunnel> queryByPage(Long current, Long pageSize, String name) {
        PageResultVO<Tunnel> resultVO = new PageResultVO<>();
        Page<Tunnel> page = new Page<>(current, pageSize);
        LambdaQueryWrapper<Tunnel> wrapper = new QueryWrapper<Tunnel>().lambda()
                .like(!StringUtils.isEmpty(name),Tunnel::getName, name);
        Page<Tunnel> tunnelPage = this.baseMapper.selectPage(page, wrapper);
        resultVO.setList(tunnelPage.getRecords());
        resultVO.setTotal(tunnelPage.getTotal());
        return resultVO;
    }
}

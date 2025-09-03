package com.lkt.tunnelFire.web.plc.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.lkt.tunnelFire.web.common.vo.PageResultVO;
import com.lkt.tunnelFire.web.plc.entity.Tunnel;


public interface TunnelService extends IService<Tunnel> {
    PageResultVO<Tunnel> queryByPage(Long current, Long pageSize, String name);
}

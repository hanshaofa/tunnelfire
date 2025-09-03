package com.lkt.tunnelFire.web.plc.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.lkt.tunnelFire.web.common.vo.PageResultVO;
import com.lkt.tunnelFire.web.plc.entity.TunnelConf;
import com.lkt.tunnelFire.web.plc.vo.TunnelConfVO;

import java.util.List;

/**
 * 隧道配置表(TunnelConf)表服务接口
 *
 * @author makejava
 * @since 2024-08-19 11:21:59
 */
public interface TunnelConfService extends IService<TunnelConf> {

    PageResultVO<TunnelConfVO> queryByPage(Long current, Long pageSize, String tunnelName, Integer tunnelId, Integer modelId,
                                           String plcIp,
                                           String plcPort);

    /**
     *
     * @param tunnelId
     */
    List<TunnelConf> listByTunnelId(String tunnelId);
}


package com.lkt.tunnelFire.web.plc.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.lkt.tunnelFire.web.common.vo.PageResultVO;
import com.lkt.tunnelFire.web.plc.entity.PlcModelConf;

/**
 * plc模型配置表(PlcModelConf)表服务接口
 *
 * @author makejava
 * @since 2024-08-19 11:21:59
 */
public interface PlcModelConfService extends IService<PlcModelConf> {

    PageResultVO<PlcModelConf> queryByPage(Long current, Long pageSize,Integer modelId,String s7Address,
                                           String dataName,
                                           String dataType);
}


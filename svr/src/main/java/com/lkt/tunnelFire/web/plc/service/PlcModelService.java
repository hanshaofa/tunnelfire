package com.lkt.tunnelFire.web.plc.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.lkt.tunnelFire.web.common.vo.PageResultVO;
import com.lkt.tunnelFire.web.plc.entity.PlcModel;

/**
 * plc模型表(PlcModel)表服务接口
 *
 * @author makejava
 * @since 2024-08-19 11:21:59
 */
public interface PlcModelService extends IService<PlcModel> {

    PageResultVO<PlcModel> queryByPage(Long current, Long pageSize,String plcName,
                                       String plcType,
                                       String status);
}


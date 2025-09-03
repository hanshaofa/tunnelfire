package com.lkt.tunnelFire.web.syslog.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.lkt.tunnelFire.web.common.vo.PageResultVO;
import com.lkt.tunnelFire.web.syslog.entity.SysLog;
import com.lkt.tunnelFire.web.syslog.vo.SysLogVO;


/**
 * <p>
 * 系统日志表 服务类
 * </p>
 *
 * @author 肖强
 * @since 2022-05-19
 */
public interface SysLogService extends IService<SysLog> {
    /**
     * @param current     当前页面
     * @param pageSize    长度
     * @param operateUser 操作用户
     * @param operateType 操作类型
     * @param operateTime 操作时间
     * @param order       排序方式
     * @param column      排序字段
     * @return list
     */
    PageResultVO<SysLogVO> getLogList(
            Long current,
            Long pageSize,
            String operateUser,
            String operateType,
            String operateTime,
            String keyword,
            String order,
            String column);

}

package com.lkt.tunnelFire.web.syslog.controller;


import com.lkt.tunnelFire.web.common.vo.PageResultVO;
import com.lkt.tunnelFire.web.syslog.service.SysLogService;
import com.lkt.tunnelFire.web.syslog.vo.SysLogVO;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * <p>
 * 系统日志表 前端控制器
 * </p>
 *
 * @author 肖强
 * @since 2022-05-19
 */
@Slf4j
@Api(tags = "系统日志查询")
@Controller
@Validated
@RestController
@RequestMapping("/logs")
public class SysLogController {

    @Autowired
    private SysLogService logService;

    /**
     * 系统日列表
     */
    @ApiOperation(value = "系统日志查询")
    @GetMapping("/list/{current}/{pageSize}")
    PageResultVO<SysLogVO> getLogList(
            @PathVariable("current") Long current,
            @PathVariable("pageSize") Long pageSize,
            String userName,
            String operateType,
            String keyword,
            String createTime,
            String order,
            String column) {
        return logService.getLogList(current, pageSize, userName, operateType, createTime,keyword, order, column);
    }

}


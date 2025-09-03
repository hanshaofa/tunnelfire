package com.lkt.tunnelFire.web.syslog.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;

import com.lkt.tunnelFire.common.mybatisplus.XPage;
import com.lkt.tunnelFire.common.utils.BeanHumpUtils;
import com.lkt.tunnelFire.web.common.vo.PageResultVO;
import com.lkt.tunnelFire.web.syslog.entity.SysLog;
import com.lkt.tunnelFire.web.syslog.mapper.SysLogMapper;
import com.lkt.tunnelFire.web.syslog.service.SysLogService;
import com.lkt.tunnelFire.web.syslog.vo.SysLogVO;
import com.lkt.tunnelFire.web.user.comm.SysUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;
import org.springframework.util.StringUtils;

import java.util.List;
import java.util.stream.Collectors;

/**
 * <p>
 * 系统日志表 服务实现类
 * </p>
 *
 * @author 肖强
 * @since 2022-05-19
 */
@Service
public class SysLogServiceImpl extends ServiceImpl<SysLogMapper, SysLog> implements SysLogService {

    @Override
    public PageResultVO<SysLogVO> getLogList(Long current, Long pageSize, String operateUser,
                                             String operateType, String operateTime, String keyword,
                                             String order, String column) {
        PageResultVO<SysLogVO> resultVO = new PageResultVO<>();

        //分页参数
        XPage<SysLog> pageParams = new XPage<>(current, pageSize, BeanHumpUtils.camelToUnderline(column), order);
        QueryWrapper<SysLog> logQueryWrapper = new QueryWrapper<>();
        logQueryWrapper.lambda().orderByDesc(SysLog::getCreateTime);


        //运维时间
        if (!StringUtils.isEmpty(operateTime)) {
            if (operateTime.contains(",")) {
                String[] installTimes = operateTime.split(",");
                Long start = SysUtils.strStartTimeForm(installTimes[0]);
                Long end = SysUtils.strEndTimeForm(installTimes[1]);
                logQueryWrapper.lambda().ge(SysLog::getCreateTime, start);
                logQueryWrapper.lambda().le(SysLog::getCreateTime, end);
            }
        }
        //操作人员
        if (!StringUtils.isEmpty(operateUser)) {
            logQueryWrapper.lambda().like(SysLog::getUserName, operateUser);
        }
        //操作类型
        if (!StringUtils.isEmpty(operateType)) {
            logQueryWrapper.lambda().like(SysLog::getOperateType, operateType);
        }
        if (!StringUtils.isEmpty(keyword)) {

            logQueryWrapper.lambda().and(tmp -> tmp.like(SysLog::getUserName, keyword).or().like(SysLog::getOperateType, keyword));

        }
        Page<SysLog> logPage = this.baseMapper.selectPage(pageParams, logQueryWrapper);
        //执行分页
        List<SysLog> records = logPage.getRecords();
        if (CollectionUtils.isEmpty(records)) {
            return resultVO;
        }
        List<SysLogVO> re = records.parallelStream().map(m -> {
            SysLogVO logVO = new SysLogVO();
            BeanUtils.copyProperties(m, logVO);
            logVO.setIsSuccess(m.getSuccess());
            return logVO;
        }).collect(Collectors.toList());

        resultVO.setList(re);
        resultVO.setTotal(logPage.getTotal());
        return resultVO;
    }
}

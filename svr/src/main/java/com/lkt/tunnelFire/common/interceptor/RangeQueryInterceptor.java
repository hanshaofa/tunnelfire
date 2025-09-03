package com.lkt.tunnelFire.common.interceptor;

import com.lkt.tunnelFire.common.utils.RequestUtils;
import com.lkt.tunnelFire.common.utils.SpringUtil;
import com.lkt.tunnelFire.common.utils.ThreadLocalUtils;
import com.lkt.tunnelFire.web.user.entity.SysOrg;
import com.lkt.tunnelFire.web.user.service.SysOrgService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.util.CollectionUtils;
import org.springframework.util.StringUtils;
import org.springframework.web.servlet.HandlerInterceptor;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Component
@Slf4j
public class RangeQueryInterceptor implements HandlerInterceptor {



    /**
     * 调用接口之前
     */
    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) {
        Map<String, String> parameters = RequestUtils.getParameters(request);
        String range = parameters.get("range");

        String org = parameters.get("orgId");
        if (StringUtils.isEmpty(org)) {
            org = parameters.get("org");
        }
//        List<Integer> orgIds = ThreadLocalUtils.getOrgIds();
//        System.out.println(Thread.currentThread().getName());
        //只查询本级
        if (StringUtils.isEmpty(org) || StringUtils.isEmpty(range) || "0".equals(range)) {
            return true;
        }

        SysOrgService sysOrgService = SpringUtil.getBean(SysOrgService.class);

        List<SysOrg> curAndNextAll = sysOrgService.getCurAndNextAll(Integer.parseInt(org));
        if (CollectionUtils.isEmpty(curAndNextAll)) {
            return true;
        }
        List<Integer> ids = curAndNextAll.parallelStream().map(SysOrg::getId).collect(Collectors.toList());
        ThreadLocalUtils.setOrgIds(ids);
        return true;
    }


}

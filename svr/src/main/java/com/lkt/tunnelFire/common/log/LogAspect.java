package com.lkt.tunnelFire.common.log;

import com.alibaba.fastjson.JSON;
import com.lkt.tunnelFire.common.satoken.SysTokenUtil;
import com.lkt.tunnelFire.common.utils.RequestUtils;
import com.lkt.tunnelFire.web.syslog.annotation.Log;
import com.lkt.tunnelFire.web.syslog.entity.SysLog;
import com.lkt.tunnelFire.web.syslog.service.SysLogService;
import com.lkt.tunnelFire.web.user.entity.SysUser;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.*;
import org.aspectj.lang.reflect.MethodSignature;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.context.request.RequestAttributes;
import org.springframework.web.context.request.RequestContextHolder;

import javax.servlet.http.HttpServletRequest;
import java.io.IOException;
import java.lang.reflect.Method;
import java.util.Objects;

/**
 * <p>
 * 系统日切面 前端控制器
 * </p>
 *
 * @author 肖强
 * @since 2022-05-19
 */
@Slf4j
@Aspect
@Component
public class LogAspect {

    @Autowired
    private SysLogService logService;
    /**
     * 统计请求的处理时间
     */
    ThreadLocal<Long> startTime = new ThreadLocal<>();

    /**
     * 置操作日志切入点 记录操作日志 在注解的位置切入代码
     */
    @Pointcut("@annotation(com.lkt.tunnelFire.web.syslog.annotation.Log)")
    public void logPointCut() {
    }

    /**
     * 接收到请求
     */
    @Before("logPointCut()")
    public void doBefore() {
        // 接收到请求，记录请求开始时间
        startTime.set(System.currentTimeMillis());
    }

    //execution(* com.lkt.equip.web.*.controller..*.*(..))
    @Pointcut("@annotation(com.lkt.tunnelFire.web.syslog.annotation.Log)")
    public void exceptionLogPointCut() {
    }

    /**
     * 正常返回
     */
    @AfterReturning(value = "logPointCut()", returning = "keys")
    public void doAfterReturning(JoinPoint joinPoint, Object keys) {
        log.info("start logging afterReturning ");
        save(joinPoint, true);
    }


    /**
     * 异常处理
     */
    @AfterThrowing(pointcut = "exceptionLogPointCut()", throwing = "e")
    public void doAfterThrowing(JoinPoint joinPoint, Throwable e) {
        save(joinPoint, false);
    }


    //获取真实IP一
    private String getIP(HttpServletRequest request) {
        if (request.getHeader("x-forwarded-for") == null) {
            return request.getRemoteAddr();
        }
        return request.getHeader("x-forwarded-for");
    }

    private void save(JoinPoint joinPoint, Boolean t) {
        // 获取RequestAttributes
        RequestAttributes requestAttributes = RequestContextHolder.getRequestAttributes();
        // 从获取RequestAttributes中获取HttpServletRequest的信息
        if (requestAttributes == null) {
            log.info("requestAttributes is null ");
            return;
        }
        HttpServletRequest request =
                (HttpServletRequest) requestAttributes.resolveReference(RequestAttributes.REFERENCE_REQUEST);
        if (request == null) {
            log.info("request is null ");
            return;
        }
        try {
            // 从切面织入点处通过反射机制获取织入点处的方法
            MethodSignature signature = (MethodSignature) joinPoint.getSignature();

            // 获取切入点所在的方法
            Method method = signature.getMethod();
            // 没有打上注解的直接返回
            Log log = method.getAnnotation(Log.class);
            if (Objects.isNull(log)) {
                return;
            }

            SysUser currUser = SysTokenUtil.getCurrUser();
            SysLog sysLog = new SysLog();

            sysLog.setUserId(currUser.getId());
            sysLog.setUserName(currUser.getName());


            sysLog.setIp(getIP(request)); // 请求IP
            // param
            if (log.type().contains("导入")) {
            } else {
                sysLog.setParam(setParam(request));
            }
            sysLog.setSuccess(t);

            sysLog.setModule(log.module().getType());
            sysLog.setOperateType(log.type());
            // 耗时
            sysLog.setTimes(System.currentTimeMillis() - startTime.get());
            logService.save(sysLog);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private String setParam(HttpServletRequest request) {
        String method = request.getMethod();
        switch (method) {
            case "GET":
            case "DELETE":
                Object o = RequestUtils.pathVariable(request);
                return JSON.toJSONString(o);
            case "POST":
            case "PUT":
                try {
                    return RequestUtils.getRequestBodeValue(request);
                } catch (IOException e) {
                    e.printStackTrace();
                }
        }
        return null;
    }


}

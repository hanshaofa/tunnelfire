package com.lkt.tunnelFire.common.handler;

import cn.dev33.satoken.exception.NotLoginException;
import cn.dev33.satoken.exception.NotPermissionException;
import com.lkt.tunnelFire.common.exception.BaseException;
import com.lkt.tunnelFire.common.result.Result;
import com.lkt.tunnelFire.common.result.SysErrorEnum;
import lombok.extern.slf4j.Slf4j;
import org.mybatis.spring.MyBatisSystemException;
import org.quartz.JobExecutionException;
import org.springframework.http.HttpStatus;
import org.springframework.validation.BindException;
import org.springframework.validation.ObjectError;
import org.springframework.web.HttpRequestMethodNotSupportedException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseBody;

import javax.servlet.http.HttpServletRequest;
import javax.validation.ConstraintViolation;
import javax.validation.ConstraintViolationException;
import java.util.stream.Collectors;

/**
 * 全局异常处理
 */
@Slf4j
@ControllerAdvice
public class GlobalDefaultExceptionHandler {


    @ExceptionHandler(BindException.class)
    @ResponseBody
    public Result<?> bindExceptionHandler(HttpServletRequest req, BindException e) {
        log.error(e.getMessage());
        return Result.error(503, e.getBindingResult().getAllErrors().get(0).getDefaultMessage());
    }

    /**
     * 登录认证失败
     */
    @ExceptionHandler(NotLoginException.class)
    @ResponseBody
    public Result<?> notLoginExceptionHandler(HttpServletRequest req, NotLoginException e) {

        String type = e.getType();
        //被踢下线
        if (type.equals(NotLoginException.KICK_OUT_MESSAGE)
                || type.equals(NotLoginException.BE_REPLACED_MESSAGE)) {
            return Result.error(SysErrorEnum.KICK_OUT_ERROR);
        }
        log.error(e.getMessage());
        //token无效
        return Result.error(SysErrorEnum.LOGIN_ERROR);
    }

    /**
     * 参数校验异常
     */
    @ExceptionHandler(MethodArgumentNotValidException.class)
    @ResponseBody
    public Result<?> paramValidExceptionHandler(HttpServletRequest req, MethodArgumentNotValidException e) {
        String result = e.getBindingResult().getAllErrors().stream()
                .map(ObjectError::getDefaultMessage)
                .collect(Collectors.joining(";"));
        log.error(e.getMessage());
        return Result.error(503, result);
    }

    /**
     * 参数校验异常
     */
    @ExceptionHandler(ConstraintViolationException.class)
    @ResponseBody
    public Result<?> constraintViolationExceptionHandler(HttpServletRequest req, ConstraintViolationException e) {
        String result = e.getConstraintViolations().stream()
                .map(ConstraintViolation::getMessage)
                .collect(Collectors.joining(";"));
        log.error(e.getMessage());
        return Result.error(503, result);
    }

    /**
     * 权限异常处理
     */
    @ExceptionHandler(NotPermissionException.class)
    @ResponseBody
    public Result<?> notPermissionExceptionHandler(HttpServletRequest req, Exception e) {
        log.error(e.getMessage());

        return Result.error(SysErrorEnum.PERMISSION_DENIED);
    }

    /**
     * 全局未捕获异常
     */
    @ExceptionHandler(Exception.class)
    @ResponseBody
    public Result<?> exceptionHandler(HttpServletRequest req, Exception e) {
        log.error(e.getMessage());
        e.printStackTrace();
        return Result.error(SysErrorEnum.INNER_ERROR);

    }
    /**
     * 基础异常(业务，系统)
     */
    @ExceptionHandler(BaseException.class)
    @ResponseBody
    public Result<?> baseException(HttpServletRequest req, BaseException e) {
        log.error(e.getMessage());
        e.printStackTrace();
        return Result.error(e.getCode(), e.getMsg());
    }

    @ExceptionHandler(HttpRequestMethodNotSupportedException.class)
    @ResponseBody
    public Result<?> httpRequestMethodNotSupportedExceptionHandler(HttpServletRequest req, Exception e) {
        log.error(e.getMessage());
        e.printStackTrace();
        return Result.error(HttpStatus.UNAUTHORIZED.value(), "请求类型不支持！");
    }

    @ExceptionHandler(MyBatisSystemException.class)
    @ResponseBody
    public Result<?> myBatisSystemExceptionHandler(HttpServletRequest req, Exception e) {
        log.error(e.getMessage());
        e.printStackTrace();
        return Result.error(HttpStatus.UNAUTHORIZED.value(), "远程数据库压力大，请联系管理员！");
    }




}
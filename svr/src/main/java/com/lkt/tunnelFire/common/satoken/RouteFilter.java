package com.lkt.tunnelFire.common.satoken;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import javax.servlet.*;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

/**
 * 跨域问题
 */
@Component
public class RouteFilter implements Filter {

   private Logger logger = LoggerFactory.getLogger(RouteFilter.class);

    @Override
    public void init(FilterConfig filterConfig) throws ServletException {

    }

    @Override
    public void doFilter(ServletRequest servletRequest, ServletResponse servletResponse, FilterChain filterChain) throws IOException, ServletException {

        HttpServletRequest request = (HttpServletRequest) servletRequest;
        HttpServletResponse response = (HttpServletResponse) servletResponse;

        logger.debug("访问路径："+request.getRequestURI());

        //允许访问跨域资源
        response.setHeader("Access-control-Allow-Origin", request.getHeader("Origin"));
        // 允许携带跨域cookie
        response.setHeader("Access-Control-Allow-Credentials","true");
        //有效时间
        response.setHeader("Access-Control-Max-Age","3600");
        //允许所有请求
        response.setHeader("Access-Control-Allow-Methods", "GET,POST,OPTIONS,PUT,DELETE");
        //允许的head参数
        response.setHeader("Access-Control-Allow-Headers", request.getHeader("Access-Control-Request-Headers"));


        //POST预请求直接返回
        if ("options".equalsIgnoreCase(request.getMethod())){
            response.getWriter().print("");
            return;
        }

        filterChain.doFilter(servletRequest,servletResponse);
    }

    @Override
    public void destroy() {

    }
}

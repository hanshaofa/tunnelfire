package com.lkt.tunnelFire.common.interceptor;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class WebAppConfigurer implements WebMvcConfigurer {
    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        //登录拦截器
        registry.addInterceptor(new LoginHandlerInterceptor()).excludePathPatterns(
                // 放行swagger相关的
                "/doc.html",
                "/api/doc.html",
                "/webjars/**",
                "/swagger-ui/**",
                "/swagger-resources/**",
                "/v3/api-docs",
                //登录接口
                "/user/login",
                "/favicon.ico",
                "/user/randomImage/**",
                "/user/reLogin",
                "/file/**",
                "/sys/schedule/**",
                "/import/**",
                "/stock/storage/print/in/**",
                "/sys/warning/list/**",
                "/stockScreen/**",
                "/spare/class/types/**",
                "/stock/racks/list/**",
                "/stock/location/listByStockIds/**",
                "/stock/location/list/**",
                "/stock/storage/exp/ou/list",
                "/stock/storage/exp/in/list",
                "/stock/storage/exp/recycling/list",
                "/static/**",
                "/monitor/**",
                "/modular/**",
                "/scene/**",
                "/system/**",
                "/plcControl/**",
                "/plcModelConf/**",
                "/plcModel/**",
                "/tunnelConf/**",
                "/tunnel/**",
                "/user/**",
                "/dict/**",
                "/org/**"
        );


        registry.addInterceptor(new RangeQueryInterceptor()).addPathPatterns(
                "/device/account/list/**",
                "/device/account/export/**",
                "/spare/list/**",
                "/spare/export/**",
                "/spare/search/**",
                "/spare/search/export/**",
                "/spare/test/test/list/**",
                "/spare/test/test/list/export/**",
                "/spare/test/list/**",
                "/stock/storage/list/**",
                "/stock/storage/list/export/**",
                "/spare/warning/list/**",
                "/device/question/global/**",
                "/device/question/export/**",
                "/device/instruments/global/**",
                "/device/instruments/export/**",
                "/device/fault/global/**",
                "/device/fault/export/**",
                "/device/contingency/global/**",
                "/device/contingency/export/**",
                "/device/software/global/list/**",
                "/device/software/export/**",
                "/device/software/update/globalList/**",
                "/device/software/update/export/**",
                "/device/doc/list/**",
                "/device/doc/papers/**",
                "/stock/list/**",
                "/stock/statistic/**",
                "/stock/storage/commonList/**",
                "/spare/searchCommon/**",
                "/device/account/list/all/**",
                "/stock/statisticsExport",
                "/stock/storage/print/in/**",
                "/sys/warning/list/**",
                "/stockScreen/**",
                "/spare/class/types**",
                "/stock/location/listByStockIds/**",
                "/stock/location/list/**",
                "/stock/storage/exp/ou/list",
                "/stock/storage/exp/in/list",
                "/stock/storage/exp/recycling/list",
                "/static/**"

        );
    }
}

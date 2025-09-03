package com.lkt.tunnelFire.common.cache;

import org.springframework.beans.BeansException;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ApplicationContextAware;
import org.springframework.stereotype.Component;

import java.util.Collection;
/**
 * <p>
 * 系统缓存
 * </p>
 *
 * @author 肖强
 * @since 2022-04-29
 */
@Component
public class GlobalCacheLocator implements ApplicationContextAware {

    private static Collection<GlobalCacheService> cacheServices;
    @Override
    public void setApplicationContext(ApplicationContext applicationContext) throws BeansException {
        cacheServices = applicationContext.getBeansOfType(GlobalCacheService.class).values();
    }

    public static GlobalCacheService getCacheService(String type) {
        for(GlobalCacheService s:cacheServices){
            if(s.isMyType(type)){
                return s;
            }
        }
        return null;
    }

    public static Collection<GlobalCacheService> getCacheService() {

        return cacheServices;
    }
}

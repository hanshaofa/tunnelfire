package com.lkt.tunnelFire.common.runner;

import com.lkt.tunnelFire.common.cache.GlobalCacheLocator;
import com.lkt.tunnelFire.common.cache.GlobalCacheService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.Collection;

/**
 * <p>
 * 系统缓存
 * </p>
 *
 * @author 肖强
 * @since 2022-10-21
 */
@Component
public class ApplicationRunner implements  CommandLineRunner {
    @Override
    public void run(String... args){
        Collection<GlobalCacheService> cacheService = GlobalCacheLocator.getCacheService();
        for(GlobalCacheService cache: cacheService){
            cache.init();
        }
    }
}

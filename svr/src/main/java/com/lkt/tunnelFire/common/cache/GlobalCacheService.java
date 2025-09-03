package com.lkt.tunnelFire.common.cache;

public interface GlobalCacheService {

    default Boolean isMyType(String cacheType) {
        String type = handleCacheTye();
        return type.equals(cacheType);

    }

    void init();

    String handleCacheTye();

    String getLabelByKey(String type,String key);

    String getCodeByLabel(String type,String label);

    void resetValue(String type);
}

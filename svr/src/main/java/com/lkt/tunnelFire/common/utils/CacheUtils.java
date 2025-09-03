package com.lkt.tunnelFire.common.utils;

import lombok.Data;
import lombok.extern.slf4j.Slf4j;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 * 缓存工具
 */
@Slf4j
public class CacheUtils {
    /**
     * 全局map
     */
    private static Map<String, cacheNode> cacheMap = new ConcurrentHashMap<>();

    @Data
    private static class cacheNode {
        private String key;
        private String value;
        private Long expire;

        public cacheNode(String key, String value, Long expire) {
            this.key = key;
            this.value = value;
            this.expire = expire + getNowTimeStamp();
        }
    }

    public static void put(String key, String value, Long period) {
        cacheNode cacheNode = new cacheNode(key, value, period);
        cacheMap.put(key, cacheNode);
    }

    public static String get(String key) {
        cacheNode cacheNode = cacheMap.get(key);
        if (cacheNode == null) {
            return null;
        }
        if (cacheNode.getExpire()-getNowTimeStamp() > 0) {
            return cacheNode.value;
        } else {
            //移除过期的
            cacheMap.remove(key);
        }
        return null;
    }

    public static Long getNowTimeStamp() {
        long time = System.currentTimeMillis();
        return (time / 1000);
    }

}

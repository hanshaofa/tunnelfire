package com.lkt.tunnelFire.common.cache;

import org.springframework.util.StringUtils;

public class CacheManager {
    /**
     * <p>
     * 系统缓存
     * </p>
     *
     * @author 肖强
     * @since 2022-04-29
     */
    public static String getDictLabelByCode(String type, String key) {
        if (!StringUtils.isEmpty(key)) {
            GlobalCacheService cacheService = GlobalCacheLocator.getCacheService(CacheConstants.DICT);
            if (cacheService != null) {
                return cacheService.getLabelByKey(type, key);
            }
        }
        return "---";
    }


    public static String getDictCodeByLabel(String type, String label) {
        GlobalCacheService cacheService = GlobalCacheLocator.getCacheService(CacheConstants.DICT);
        if (cacheService != null) {
            return cacheService.getCodeByLabel(type, label);
        }
        return null;
    }

    public static String getUserNameById(Integer id) {
        GlobalCacheService cacheService = GlobalCacheLocator.getCacheService(CacheConstants.USER);
        if (cacheService != null) {
            return cacheService.getLabelByKey(null, id + "");
        }
        return "**";
    }

    public static String getUserIdByName(String name) {
        GlobalCacheService cacheService = GlobalCacheLocator.getCacheService(CacheConstants.USER);
        if (cacheService != null) {
            return cacheService.getCodeByLabel(null, name);
        }
        return "**";
    }

    public static String getOrgIdByName(String name) {
        GlobalCacheService cacheService = GlobalCacheLocator.getCacheService(CacheConstants.ORG);
        if (cacheService != null) {
            return cacheService.getCodeByLabel(null, name);
        }
        return "**";
    }

    public static String getOrgNameById(Integer id) {
        GlobalCacheService cacheService = GlobalCacheLocator.getCacheService(CacheConstants.ORG);
        if (cacheService != null) {
            return cacheService.getLabelByKey(null, id + "");
        }
        return "**";
    }

    public static String getDictTreeLabelByCode(String code) {
        GlobalCacheService cacheService = GlobalCacheLocator.getCacheService(CacheConstants.DICT_TREE);
        if (cacheService != null) {
            return cacheService.getCodeByLabel(null, code);
        }
        return "**";
    }


    public static String getSysConfig(String type) {
        GlobalCacheService cacheService = GlobalCacheLocator.getCacheService(CacheConstants.CONFIG);
        if (cacheService != null) {
            return cacheService.getCodeByLabel(null, type);
        }
        return "**";
    }

    public static void resetDictCache(Integer id) {
        GlobalCacheService cacheService = GlobalCacheLocator.getCacheService(CacheConstants.DICT);
        if (cacheService != null) {
            cacheService.resetValue(id + "");
        }
    }

    public static void resetUserCache(Integer id) {
        GlobalCacheService cacheService = GlobalCacheLocator.getCacheService(CacheConstants.USER);
        if (cacheService != null) {
            cacheService.resetValue(id + "");
        }
    }

    public static void resetDictTreeCache(String type) {
        GlobalCacheService cacheService = GlobalCacheLocator.getCacheService(CacheConstants.DICT_TREE);
        if (cacheService != null) {
            cacheService.resetValue(type);
        }
    }


    public static void resetOrgTreeCache(Integer type) {
        GlobalCacheService cacheService = GlobalCacheLocator.getCacheService(CacheConstants.ORG);
        if (cacheService != null) {
            cacheService.resetValue(type + "");
        }
    }

    public static void resetConfigCache(String type) {
        GlobalCacheService cacheService = GlobalCacheLocator.getCacheService(CacheConstants.CONFIG);
        if (cacheService != null) {
            cacheService.resetValue(type + "");
        }
    }

    /**
     * 重新更新数据字段缓存
     */
    public static void refreshDictCache() {
        GlobalCacheService cacheService = GlobalCacheLocator.getCacheService(CacheConstants.DICT);
        if (cacheService != null) {
            cacheService.init();
        }
    }
}

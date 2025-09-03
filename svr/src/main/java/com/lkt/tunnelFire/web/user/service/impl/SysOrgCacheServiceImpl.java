package com.lkt.tunnelFire.web.user.service.impl;

import com.lkt.tunnelFire.common.cache.CacheConstants;
import com.lkt.tunnelFire.common.cache.GlobalCacheService;
import com.lkt.tunnelFire.web.user.entity.SysOrg;
import com.lkt.tunnelFire.web.user.service.SysOrgService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class SysOrgCacheServiceImpl implements GlobalCacheService {
    private static Map<Integer, String> map;

    private static final Object lock = new Object();
    @Autowired
    private SysOrgService sysOrgService;

    @Override
    public String handleCacheTye() {
        return CacheConstants.ORG;
    }

    @Override
    public String getLabelByKey(String type, String key) {
        return map.get(Integer.parseInt(key));
    }

    @Override
    public String getCodeByLabel(String type, String label) {
        for (Map.Entry<Integer, String> entry : map.entrySet()) {
            String value = entry.getValue();
            if (value.equals(label)) {
                return entry.getKey() + "";
            }
        }
        return null;
    }

    @Override
    public void resetValue(String type) {
        synchronized (lock) {
            int i = Integer.parseInt(type);
            SysOrg byId = sysOrgService.getById(i);
            if (byId == null) {
                map.remove(i);
            } else {
                map.put(i, byId.getName());
            }
        }
    }

    @Override
    public void init() {
        map = new ConcurrentHashMap<>();
        List<SysOrg> list = sysOrgService.list();
        if (CollectionUtils.isEmpty(list)) {
            return;
        }
        for (SysOrg org : list) {
            map.put(org.getId(), org.getName());
        }
    }
}

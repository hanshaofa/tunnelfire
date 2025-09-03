package com.lkt.tunnelFire.web.dict.service.impl;

import com.lkt.tunnelFire.common.cache.CacheConstants;
import com.lkt.tunnelFire.common.cache.GlobalCacheService;
import com.lkt.tunnelFire.web.dict.entity.SysDict;
import com.lkt.tunnelFire.web.dict.entity.SysDictItem;
import com.lkt.tunnelFire.web.dict.service.SysDictItemService;
import com.lkt.tunnelFire.web.dict.service.SysDictService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Collectors;

/**
 * <p>
 * 系统缓存
 * </p>
 *
 * @author 肖强
 * @since 2022-04-29
 */
@Service
public class DictCacheServiceImpl implements GlobalCacheService {

    private static Map<String, List<SysDictItem>> map;

    private static final Object lock = new Object();

    @Autowired
    private SysDictService sysDictService;
    @Autowired
    private SysDictItemService itemService;

    @Override
    public void init() {
        map = new ConcurrentHashMap<>();
        List<SysDict> dict = sysDictService.list();
        List<SysDictItem> items = itemService.list();
        if (CollectionUtils.isEmpty(dict)) {
            return;
        }
        for (SysDict di : dict) {
            List<SysDictItem> dictItems = items.parallelStream().filter(m ->
                    m.getDictId().equals(di.getId())).collect(Collectors.toList());
            map.put(di.getCode(), dictItems);
        }
    }

    @Override
    public String handleCacheTye() {
        return CacheConstants.DICT;
    }

    @Override
    public String getLabelByKey(String type, String key) {
        List<SysDictItem> sysDictItems = map.get(type);
        if (!CollectionUtils.isEmpty(sysDictItems)) {
            List<SysDictItem> dictItems = sysDictItems.parallelStream().filter(m ->
                    key.equals(m.getValue())).collect(Collectors.toList());
            if (!CollectionUtils.isEmpty(dictItems)) {
                return dictItems.get(0).getText();
            }
        }
        return "---";
    }

    @Override
    public String getCodeByLabel(String type, String label) {
        List<SysDictItem> sysDictItems = map.get(type);
        if (!CollectionUtils.isEmpty(sysDictItems)) {
            List<SysDictItem> dictItems = sysDictItems.parallelStream().filter(m ->
                    label.equals(m.getText())).collect(Collectors.toList());
            if (!CollectionUtils.isEmpty(dictItems)) {
                return dictItems.get(0).getValue();
            }
        }
        return null;
    }

    @Override
    public void resetValue(String type) {
        synchronized (lock) {
            List<SysDictItem> dictItems = itemService.allItemByDictId(Integer.parseInt(type));
            map.put(type, dictItems);
        }
    }



}

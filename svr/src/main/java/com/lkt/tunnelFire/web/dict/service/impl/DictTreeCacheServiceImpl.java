package com.lkt.tunnelFire.web.dict.service.impl;

import com.lkt.tunnelFire.common.cache.CacheConstants;
import com.lkt.tunnelFire.common.cache.GlobalCacheService;
import com.lkt.tunnelFire.web.dict.entity.SysDictTree;
import com.lkt.tunnelFire.web.dict.service.SysDictTreeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 * <p>
 * 系统缓存
 * </p>
 *
 * @author 肖强
 * @since 2022-04-29
 */
@Service
public class DictTreeCacheServiceImpl implements GlobalCacheService {

    private static Map<String, SysDictTree> map;

    private static final Object lock = new Object();

    @Autowired
    private SysDictTreeService dictTreeService;


    @Override
    public void init() {
        map = new ConcurrentHashMap<>();
        List<SysDictTree> list = dictTreeService.list();
        if (CollectionUtils.isEmpty(list)) {
            return;
        }
        for (SysDictTree di : list) {
            map.put(di.getCode(), di);
        }
    }

    @Override
    public String handleCacheTye() {
        return CacheConstants.DICT_TREE;
    }

    @Override
    public String getLabelByKey(String type, String key) {
        SysDictTree sysDictTree = map.get(key);
        if(sysDictTree!=null){
            return sysDictTree.getLabel();
        }
        return "---";
    }

    @Override
    public String getCodeByLabel(String type, String label) {

        return "---";
    }

    @Override
    public void resetValue(String type) {
        synchronized (lock) {
            SysDictTree byCode = dictTreeService.getByCode(type);
            if(byCode==null){
                map.remove(type);
            }else{
                map.put(type,byCode);
            }
        }
    }


}

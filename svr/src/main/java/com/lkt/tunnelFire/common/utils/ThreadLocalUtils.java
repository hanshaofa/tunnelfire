package com.lkt.tunnelFire.common.utils;

import org.springframework.util.CollectionUtils;

import java.util.List;

public class ThreadLocalUtils {
    public static final ThreadLocal<List<Integer>> orgIds = new ThreadLocal<>();


    public static void setOrgIds(List<Integer> ids) {
        orgIds.set(ids);
    }


    public static List<Integer> getOrgIds() {
        return orgIds.get();
    }

    public static void remove() {
         orgIds.remove();
    }


    public static Integer deal(Integer orgId){
        List<Integer> orgIds = getOrgIds();

       if(CollectionUtils.isEmpty(orgIds)){
            return orgId;
        }else{
           return null;
       }
    }
}

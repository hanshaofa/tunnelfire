package com.lkt.tunnelFire.common.keygenerator;

import org.springframework.cache.interceptor.KeyGenerator;
import org.springframework.cache.interceptor.SimpleKey;
import org.springframework.stereotype.Service;

import java.lang.reflect.Method;

/**
 * @description:
 * @author: lyj
 * @date: Created in 2021-12-20 10:27
 * @version:
 * @modified By:
 */
@Service("paramCacheKeyGenerator")
public class ParamKeyGenerator implements KeyGenerator {

    @Override
    public Object generate(Object o, Method method, Object... params) {
        if (params != null && params.length != 0) {
            StringBuilder key = new StringBuilder();

            for (int i = 0; i < params.length; ++i) {
                if (i > 0) {
                    key.append(".");
                }
                if (params[i] == null) {
                    key.append("NULL");
                } else {
                    key.append(params[i].toString().toUpperCase() + "");
                }
            }
            return key.toString();
        } else {
            return SimpleKey.EMPTY;
        }
    }
}

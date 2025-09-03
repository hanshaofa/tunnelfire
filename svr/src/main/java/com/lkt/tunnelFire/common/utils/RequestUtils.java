package com.lkt.tunnelFire.common.utils;

import com.lkt.tunnelFire.common.filter.WebHttpServletRequestWrapper;
import org.springframework.web.servlet.HandlerMapping;

import javax.servlet.http.HttpServletRequest;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.HashMap;
import java.util.Map;

public class RequestUtils {
    /**
     * 获取request body
     *
     * @param request request
     * @return String
     * @throws IOException e
     */
    public static String getRequestBodeValue(HttpServletRequest request) throws IOException {
        StringBuilder sb = new StringBuilder();
        WebHttpServletRequestWrapper webHttpServletRequestWrapper = new WebHttpServletRequestWrapper(request);
        InputStream is = webHttpServletRequestWrapper.getInputStream();
        BufferedReader br = new BufferedReader(new InputStreamReader(is));
        String str;
        while ((str = br.readLine()) != null) {
            sb.append(str);
        }
        return sb.toString();
    }

    /**
     * get请求 ?a=1&b=2
     *
     * @param request re
     * @return map
     */
    public static Map<String, String> getParameters(HttpServletRequest request) {
        Map<String, String[]> parameterMap = request.getParameterMap();
        Map<String, String> result = new HashMap<>();
        parameterMap.forEach((key, value) -> result.put(key,value[0]));
        return result;
    }

    /**
     * 路径变量http:xxx:/xx/123
     *
     * @param request re
     * @return map
     */
    public static  Object pathVariable(HttpServletRequest request) {
        //路径变量
       return request.getAttribute(HandlerMapping.URI_TEMPLATE_VARIABLES_ATTRIBUTE);
    }
}

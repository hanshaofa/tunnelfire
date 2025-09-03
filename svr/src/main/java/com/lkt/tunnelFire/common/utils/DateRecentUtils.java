package com.lkt.tunnelFire.common.utils;

import com.lkt.tunnelFire.web.common.conn.CommonConstants;

import java.text.SimpleDateFormat;
import java.util.*;
import java.util.function.Function;

/**
 * 获取坐标横轴的日期
 */
public class DateRecentUtils {
    public static final String YY_MM = "yyyyMM";
    public static final String YY_MM_DD = "yyyyMMdd";
    public static final String YY_MM_DD_HH = "yyyyMMddHH";
    public static final String YY_MM_ = "yyyy-MM";
    public static final String YY_MM_DD_ = "yyyy-MM-dd";
    public static final String YY_MM_DD_HH_ = "yyyy-MM-dd-HH";

    /**
     * 获取最近的月份
     *
     * @param date         时间
     * @param recent       获取的数量
     * @param isIncludeNow 是否包含当前时间
     * @param amount       区间
     * @param isSimplify   是否简单
     * @return List<String>
     */
    public static List<String> getRecentMonth(Date date, int recent, boolean isIncludeNow, int amount, boolean isSimplify) {
        return get(date, recent, isIncludeNow, isSimplify ? YY_MM : YY_MM_, o -> {
            o.add(Calendar.MONTH, amount);
            return o;
        });
    }
    public static List<String> getRecentMonth(int recent, boolean isIncludeNow, boolean isSimplify) {
        return getRecentMonth(new Date(), recent, isIncludeNow, -1, isSimplify);
    }

    /**
     * 获取最近的日
     *
     * @param date         时间
     * @param recent       获取的数量
     * @param isIncludeNow 是否包含当前时间
     * @param amount       区间
     * @param isSimplify   是否简单
     * @return List<String>
     */
    public static List<String> getRecentDay(Date date, int recent, boolean isIncludeNow, int amount, boolean isSimplify) {
        return get(date, recent, isIncludeNow, isSimplify ? YY_MM_DD : YY_MM_DD_, o -> {
            o.add(Calendar.DAY_OF_MONTH, amount);
            return o;
        });
    }
    public static List<String> getRecentDay(int recent, boolean isIncludeNow, boolean isSimplify) {
        return getRecentDay(new Date(), recent, isIncludeNow, -1, isSimplify);
    }

    /**
     * 获取最近的小时
     *
     * @param date         时间
     * @param recent       获取的数量
     * @param isIncludeNow 是否包含当前时间
     * @param amount       区间
     * @param isSimplify   是否简单
     * @return List<String>
     */
    public static List<String> getRecentHour(Date date, int recent, boolean isIncludeNow, int amount, boolean isSimplify) {
        return get(date, recent, isIncludeNow, isSimplify ? YY_MM_DD_HH : YY_MM_DD_HH_, o -> {
            o.add(Calendar.HOUR, amount);
            return o;
        });
    }
    public static List<String> getRecentHour(int recent, boolean isIncludeNow, boolean isSimplify) {
        return getRecentHour(new Date(), recent, isIncludeNow, -1, isSimplify);
    }

    public static List<String> get(Date date, int recent, boolean isIncludeNow, String pattern, Function<Calendar, Calendar> function) {
        List<String> list = new ArrayList<>();
        Calendar calendar = Calendar.getInstance();
        SimpleDateFormat sdfYm = new SimpleDateFormat(pattern);
        calendar.setTime(date);

        if (isIncludeNow) {
            list.add(sdfYm.format(calendar.getTime()));
            recent -= 1;
        }
        for (int i = 0; i < recent; i++) {
            calendar = function.apply(calendar);
            list.add(sdfYm.format(calendar.getTime()));
        }
        Collections.reverse(list);
        return list;
    }

    public static void main(String[] args) {
//        System.out.println(getRecentMonth(5, true, true));
//        System.out.println(getRecentMonth(5, false, true));
//        System.out.println("======================");
//        System.out.println(getRecentDay(5, true, true));
        System.out.println(getRecentDay(5, true, false));
//        System.out.println("======================");
//        System.out.println(getRecentHour(5, true, true));
//        System.out.println(getRecentHour(5, false, true));
    }

    public static List<String> getDateListByType(Integer type){
        if (type == CommonConstants.DATE_TYPE_30_DAY) {
           return getRecentDay(30, true, false);
        }

        if (type == CommonConstants.DATE_TYPE_HALF_YEAR) {
            return getRecentMonth(6, true, false);
        }

        if (type == CommonConstants.DATE_TYPE_ONE_YEAR) {
            return getRecentMonth(12, true, false);
        }
        return null;
    }
}

package com.lkt.tunnelFire.web.common.util;

import cn.hutool.core.date.DateTime;
import cn.hutool.core.util.ObjectUtil;
import com.lkt.tunnelFire.common.utils.SortUtils;
import com.lkt.tunnelFire.common.utils.UserSessionUtils;
import com.lkt.tunnelFire.web.common.conn.CommonConstants;
import com.lkt.tunnelFire.web.user.comm.SysUtils;
import com.lkt.tunnelFire.web.user.entity.SysUser;

import java.time.LocalDate;
import java.time.Period;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

public class CommonUtils {

    /**
     * 计算距离目前之前偏移时间
     *
     * @param type 类型
     * @return unix
     */
    public static Long getOffsetNowByType(int type) {
        Date now = new DateTime();
        Calendar nowCa = Calendar.getInstance();
        nowCa.setTime(now);

        if (type == CommonConstants.DATE_TYPE_30_DAY) {
            nowCa.add(Calendar.DATE, -30);
        }

        if (type == CommonConstants.DATE_TYPE_HALF_YEAR) {
            nowCa.add(Calendar.MONTH, -6);
        }

        if (type == CommonConstants.DATE_TYPE_ONE_YEAR) {
            nowCa.add(Calendar.YEAR, -1);
        }
        return nowCa.getTime().getTime();
    }

    /**
     * 生成编码
     *
     * @param id id
     * @return 编码
     */
    public static String genCode(String pre, Integer id) {
        if (id < 10) {
            return pre + "0000000" + id;
        }
        if (id < 100) {
            return pre + "000000" + id;
        }
        if (id < 1000) {
            return pre + "00000" + id;
        }
        if (id < 10000) {
            return pre + "0000" + id;
        }
        if (id < 100000) {
            return pre + "000" + id;
        }
        if (id < 1000000) {
            return pre + "00" + id;
        }
        if (id < 10000000) {
            return pre + "0" + id;
        }
        if (id < 100000000) {
            return pre + id;
        }
        return pre + id;
    }

    public static <T> List<T> getPageLimit(List<T> dataList, long pageNum, long pageSize, String order, String column) {

        if (dataList.size() > 0) {
            Class<?> aClass = dataList.get(0).getClass();
            boolean hasField = hasField(aClass, column);
            if (hasField) {
                SortUtils.sort(dataList, column, "asc".equals(order));
            }
        }

        List<T> collect = dataList.stream().skip(pageNum * pageSize).limit(pageSize).collect(Collectors.toList());
        return collect;
    }

    /**
     * 判断是否存在字段
     *
     * @return
     */
    public static boolean hasField(Class<?> clazz, String filedName) {
        boolean hasField = false;
        try {
            clazz.getDeclaredField("fieldName");
            hasField = true;
        } catch (NoSuchFieldException e) {
            hasField = false;
        }
        return hasField;
    }

    public static List<Integer> splitWith(String sp) {

        ArrayList<Integer> integers = new ArrayList<>();
        if (sp.contains(",")) {
            String[] split = sp.split(",");
            for (String s : split) {
                integers.add(Integer.parseInt(s));
            }
        } else {
            integers.add(Integer.parseInt(sp));
        }


        return integers;
    }

    public static Integer offsetMonth(long begin, long end) {

        Date beginDate = new Date(begin);
        Date ebdDate = new Date(end);

        Calendar beginCalender = Calendar.getInstance();
        beginCalender.setTime(beginDate);

        Calendar endCalender = Calendar.getInstance();
        beginCalender.setTime(ebdDate);

        int i = beginCalender.get(Calendar.YEAR);
        int i1 = beginCalender.get(Calendar.MONTH);
        int i2 = beginCalender.get(Calendar.DAY_OF_MONTH);

        LocalDate a = LocalDate.of(beginCalender.get(Calendar.YEAR), beginCalender.get(Calendar.MONTH) + 1,
                beginCalender.get(Calendar.DAY_OF_MONTH));
        LocalDate b = LocalDate.of(endCalender.get(Calendar.YEAR), endCalender.get(Calendar.MONTH) + 1,
                endCalender.get(Calendar.DAY_OF_MONTH));

        Period period = Period.between(a, b);
        int years = period.getYears();
        int months = period.getMonths();

        int totalMonths = years * 12 + months;
        return totalMonths;
    }


    /**
     * 随机生成编码  时间戳+用户id
     *
     * @return
     */
    public static String randomCode() {
        SysUser curUser = UserSessionUtils.getCurUser();
        return String.valueOf(SysUtils.nowUnix()) + curUser.getId();
    }

    public static Object checkNullStr(Object unit) {
        if (ObjectUtil.isEmpty(unit)) {
            return "";
        } else {
            return String.valueOf(unit);
        }
    }
}

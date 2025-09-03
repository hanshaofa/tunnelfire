package com.lkt.tunnelFire.web.user.comm;

import cn.dev33.satoken.session.SaSession;
import cn.dev33.satoken.stp.SaTokenInfo;
import cn.dev33.satoken.stp.StpUtil;
import cn.hutool.core.date.DateTime;
import com.lkt.tunnelFire.constant.BaseConstants;
import com.lkt.tunnelFire.web.user.entity.SysUser;
import com.lkt.tunnelFire.web.user.vo.UserInfoVO;
import lombok.extern.slf4j.Slf4j;
import org.springframework.util.CollectionUtils;
import org.springframework.util.StringUtils;

import java.text.DecimalFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.Instant;
import java.time.LocalDate;
import java.time.Period;
import java.time.ZoneId;
import java.util.*;
import java.util.stream.Collectors;

/**
 * 系统工具方法
 */
@Slf4j
public class SysUtils {

    public static final Long DAY = 86399000L;

    /**
     * 用户登录设置token
     *
     * @return token
     */
    public static void sysLogin(UserInfoVO userInfoVO) {
        SysUser sysUser = userInfoVO.getSysUser();
        //sa-token 登录
        StpUtil.login(sysUser.getId());
        // 获取token
        SaTokenInfo tokenInfo = StpUtil.getTokenInfo();
        // 获取session
        SaSession session = StpUtil.getSession();
        // 设置用户信息
        userInfoVO.setToken(tokenInfo.getTokenValue());
        session.set(BaseConstants.SESSION_USER_KEY, userInfoVO);
    }


    /**
     * 时间转 字符串
     *
     * @param date 日期
     * @param f    form
     * @return String
     */
    public static String dateToStr(Date date, String f) {

        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(f);
        return simpleDateFormat.format(date);

    }


    /**
     * 字符串转时间
     *
     * @param s 日期
     * @param f 格式
     * @return 结果
     */
    public static Date strToDate(String s, String f) {
        Date parse;
        try {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat(f);
            parse = simpleDateFormat.parse(s);
        } catch (ParseException e) {
            return null;
        }
        return parse;
    }

    /**
     * 获取当前 unixTime
     *
     * @return long
     */
    public static long nowUnix() {
        return new Date().getTime();
    }


    /**
     * 获取当前 unixTime
     *
     * @return long
     */
    public static String unixToDate(Long unix) {
        Date date = new Date(unix);
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy/MM/dd HH:mm:ss");
        String format = simpleDateFormat.format(date);
        return format;
    }

    public static String unixToDateF(Long unix) {
        if (unix == null) {
            return "";
        }
        Calendar calendar = Calendar.getInstance(Locale.CHINA);
        calendar.setTimeInMillis(unix);

        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy/MM/dd");
        String format = simpleDateFormat.format(calendar.getTime());
        return format;
    }

    /**
     * 根据开始时间与结束时间 计算工期时长
     * beginDate 开始时间 时间格式 (yyyy-MM-dd)
     * beginDate 结束时间 时间格式 (yyyy-MM-dd)
     */
    public static String dateOffset(Long beginUnix, Long endUnix) {
        if (beginUnix == null || endUnix == null) {
            return "";
        }
        if (beginUnix > endUnix) {
            return "超期";
        }
        Date beginDate = new DateTime(beginUnix);
        Date endDate = new DateTime(endUnix);


        //将Date类型转化为LocalDate
        ZoneId zoneId = ZoneId.systemDefault();
        Instant instant = beginDate.toInstant();
        LocalDate localDate1 = instant.atZone(zoneId).toLocalDate();
        Instant instant2 = endDate.toInstant();
        LocalDate localDate2 = instant2.atZone(zoneId).toLocalDate();

        Period period = Period.between(localDate1, localDate2);

        StringBuilder sb = new StringBuilder();
        if (period.getYears() != 0) {
            sb.append(period.getYears()).append("年");
        }
        System.out.println("相差年份：" + period.getYears());
        System.out.println("相差月份：" + period.getMonths());
        if (period.getMonths() != 0) {
            sb.append(period.getMonths()).append("月");
        }
        System.out.println("相差天数：" + period.getDays());
        if (period.getDays() != 0) {
            sb.append(period.getDays()).append("天");
        }

        return sb.toString();
    }

    public static String msToDays(Long unix) {
        if (unix == null) {
            return "未知";
        }
        long l = unix / 1000;
        long days = l / 86400;

        long year = days / 365;
        if (year > 0) {
            return year + "年" + (days % 365) + "天";
        }
        return days + "天";


    }


    /**
     * 时间偏移
     *
     * @param beginUnix  开始时间
     * @param totalMonth 一共几个月
     * @return 结束时间
     */
    public static Long dateOffset(Long beginUnix, Integer totalMonth) {
        if (beginUnix == null || totalMonth == null) {
            return null;
        }
        Date date = new Date(beginUnix);
        Calendar begin = Calendar.getInstance();
        begin.setTime(date);
        int year = begin.get(Calendar.YEAR);
        int month = begin.get(Calendar.MONTH);
        int day = begin.get(Calendar.DAY_OF_MONTH);
        // days  多少天后的日期
        int newMonth = month + totalMonth;
        begin.set(Calendar.YEAR, year);
        begin.set(Calendar.MONTH, newMonth);
        begin.set(Calendar.DAY_OF_MONTH, day);
        Date time = begin.getTime();
        return time.getTime();

    }

    /**
     * 计算两个时间差多少天
     *
     * @param begin 开始
     * @param end   结束
     * @return 天数
     */
    public static Integer getOffsetDays(Long begin, Long end) {
        if (end == null) {
            return 0;
        }
        int day;
        day = Math.toIntExact((end - begin) / (24 * 60 * 60 * 1000));
        return day;
    }

    public static Long strStartTimeForm(String timeStr) {
        if (StringUtils.isEmpty(timeStr)) {
            return 0L;
        }
        long unix = Long.parseLong(timeStr);
        Date date = new Date(unix);
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd");
        String format = simpleDateFormat.format(date);
        log.info("strStartTimeForm ---> timeStr {}  format {}", timeStr, format);
        try {
            Date parse = simpleDateFormat.parse(format);
            log.info("strStartTimeForm ---> timeStr {}  result {}", timeStr, parse.getTime());
            return parse.getTime();

        } catch (ParseException e) {
            e.printStackTrace();
        }
        return 0L;
    }

    public static Long strEndTimeForm(String timeStr) {
        if (StringUtils.isEmpty(timeStr)) {
            return 0L;
        }
        Long aLong = strStartTimeForm(timeStr);
        log.info("strEndTimeForm ---> timeStr {}  result {}", timeStr, aLong + DAY);
        return aLong + DAY;
    }


    public static List<Integer> getIds(String ids) {
        if (StringUtils.isEmpty(ids)) {
            return null;
        }
        String[] strings = ids.split(",");
        List<String> list = Arrays.asList(strings);
        return list.stream().map(Integer::valueOf).collect(Collectors.toList());
    }


    /**
     * 通用情况
     */
    public static String getGenerality(String currency) {

        if (currency == null) return "";
        return currency;
    }

    public static <T> List<T> getPageLimit(List<T> dataList, long pageNum, long pageSize) {
        if (CollectionUtils.isEmpty(dataList)) {
            return new ArrayList<>();
        }
        List<T> collect = dataList.stream().skip(pageNum * pageSize).limit(pageSize).collect(Collectors.toList());
        return collect;
    }

    /**
     * 获当年第一天日期
     *
     * @return Date
     */
    public static Long getFirstOfYear() {

        Calendar currCal = Calendar.getInstance();
        int currentYear = currCal.get(Calendar.YEAR);

        Calendar calendar = Calendar.getInstance();
        calendar.clear();
        calendar.set(Calendar.YEAR, currentYear);
        System.out.println(calendar.getTime().getTime());
        return calendar.getTime().getTime();
    }

    public static Double formatPercent(Integer s, Integer d) {

        double x = (double) s / (double) d;
        String format = new DecimalFormat("#.00").format(x * 100);
        return Double.parseDouble(format);
    }


    public static Integer getCurMonth() {

        Calendar currCal = Calendar.getInstance();


        return currCal.get(Calendar.MONTH) + 1;
    }


    public static Integer getCurYear() {

        Calendar currCal = Calendar.getInstance();


        return currCal.get(Calendar.YEAR);
    }

    public static Integer getCurWeek() {

        Calendar calendar = Calendar.getInstance();
        calendar.clear();
        return calendar.getWeeksInWeekYear();
    }

    public static Integer getQuarter() {

        Calendar calendar = Calendar.getInstance();
        int month = calendar.get(Calendar.MONTH) + 1;
        return (month / 3) + 1;
    }


}

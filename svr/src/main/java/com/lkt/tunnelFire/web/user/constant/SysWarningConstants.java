package com.lkt.tunnelFire.web.user.constant;

public class SysWarningConstants {


    //库存不足提醒
    public static final String INSUFFICIENT_INVENTORY_TITLE = "库存不足";

    public static final String INSUFFICIENT_INVENTORY_CONTENT = "%s 物品名称：%s ,型号 : %s ,物资数量: %s ,小于最库存小安全值 %s, 请及时补齐库存!";

    public static final Integer INSUFFICIENT_INVENTORY_TYPE = 1;
    // 应归还物资提醒
    public static final String RETURNABLE_MATERIALS_TITLE = "应回收物品";
    //数量(计量单位)、存放位置、领用单位、领用人、领用日期、计划回收日期
    public static final String RETURNABLE_MATERIALS_CONTENT = "%s  出库编码 ：%s , 物品编号 :%s , 物品名称：%s ,型号 : %s , " +
            "数量%s（%s），存放位置：%s,领用单位：%s，领用人：%s，领用日期：%s,计划回收日期 ：%s , 请及时回收物资入库!";

    public static final Integer RETURNABLE_MATERIALS_TYPE = 2;


    // 有效期到期提醒
    public static final String EXPIRE_MATERIALS_TITLE = "有效期临期";

    public static final String EXPIRE_MATERIALS_CONTENT = "%s 物品编号 :%s,物品名称 ：%s , 型号 ：%s , 物资数量 ：%s , 保质期 ：%s 天, 出厂日期" +
            " ：%s , 请及时对临期物资出库!";

    public static final Integer EXPIRE_MATERIALS_TYPE = 3;


    // 调拨提醒
    public static final String ALLOT_MATERIALS_TITLE = "物品调拨";

    public static final String ALLOT_MATERIALS_CONTENT = "调出仓库 ：%s , 调入仓库 ：%s , 物资数量 ：%s 调拨时间 ：%s , 请及时确认!";

    public static final Integer ALLOT_MATERIALS_TYPE = 4;


    // 报损提醒
    public static final String LOSS_MATERIALS_TITLE = "物品报损";

    public static final String LOSS_MATERIALS_CONTENT = "%s ,物品编号 :%s ,物品名称：%s ,型号 : %s ,报损数量: %s , 报损时间：%s ," +
            "及时采取相应的措施，避免物资浪费和损失!";

    public static final Integer LOSS_MATERIALS_TYPE = 5;


    //库存不足提醒
    public static final String SPECIAL_INSUFFICIENT_INVENTORY_TITLE = "库存不足提醒";

    public static final String SPECIAL_INSUFFICIENT_INVENTORY_CONTENT = "仓库：%s 物品名称：%s ,型号 : %s ,物资数量: %s ,小于最库存小安全值 " +
            "%s, 请及时补齐库存!";

    public static final Integer SPECIAL_INSUFFICIENT_INVENTORY_TYPE = 6;


    /**
     * 有效期到期 告警
     */
    public static final String ALARM_EXPIRE_MATERIALS_TITLE = "有效期超期告警";
    /**
     * 有效期到期 告警
     */
    public static final String ALARM_EXPIRE_MATERIALS_CONTENT = "%s 物品编号 :%s,物品名称 ：%s , 型号 ：%s , 物资数量 ：%s , 保质期 ：%s " +
            "天, 出厂日期 ：%s , 物品已过期，请及时处理!";
    /**
     * 有效期到期 告警
     */
    public static final Integer ALARM_EXPIRE_MATERIALS_TYPE = 7;


    // 应归还物资 过期告警
    public static final String ALARM_RETURNABLE_MATERIALS_TITLE = "应回收物品过期告警";

    public static final String ALARM_RETURNABLE_MATERIALS_CONTENT = "%s  出库编码 ：%s , 物品编号 :%s , 物品名称：%s ,型号 : %s ," +
            "数量%s（%s），存放位置：%s,领用单位：%s，领用人：%s，领用日期：%s,计划回收日期 ：%s , 已过期，请及时回收物资入库!";

    public static final Integer ALARM_RETURNABLE_MATERIALS_TYPE = 8;
}

package com.lkt.tunnelFire.web.user.constant;

public class SysConstants {

    public final static int MESSAGE_READ = 1;

    public final static int MESSAGE_UNREAD = 0;

    public final static int MESSAGE_SYS = 0;

    public final static int MESSAGE_LIFE = 1;
    public final static int MESSAGE_STOCK = 2;
    public final static int MESSAGE_TEST = 3;
    public final static int MESSAGE_TRANS = 4;

    /**
     * 账号锁定 1
     */
    public final static Integer ACCOUNT_LOCKED = 1;


    /**
     * 账号未锁定 0
     */
    public final static Integer ACCOUNT_UNLOCK = 0;

    /**
     * 借用申请状态 BORROW_APPLY_STATUS_1 待审批借用申请
     */
    public static final Integer MESSAGE_BORROW_APPLY_STATUS_1 = 11;
    /**
     * 借用申请状态 BORROW_APPLY_STATUS_2 同意借用
     */
    public static final Integer MESSAGE_BORROW_APPLY_STATUS_2 = 12;
    /**
     * 借用申请状态 BORROW_APPLY_STATUS_3 拒绝借用
     */
    public static final Integer MESSAGE_BORROW_APPLY_STATUS_3 = 13;
    /**
     * 借用申请状态 BORROW_APPLY_STATUS_4 借用规划申请中
     */
    public static final Integer MESSAGE_BORROW_APPLY_STATUS_4 = 14;
    /**
     * 借用申请状态 BORROW_APPLY_STATUS_5 已归还5（归还申请同意）
     */
    public static final Integer MESSAGE_BORROW_APPLY_STATUS_5 = 15;
    /**
     * 借用申请状态 BORROW_APPLY_STATUS_6 拒绝规划6
     */
    public static final Integer MESSAGE_BORROW_APPLY_STATUS_6 = 16;


    /**
     * 借用  撤销申请
     */
    public static final Integer MESSAGE_BORROW_CANCEL_APPLY = 17;

    /**
     * 调拨消息 MESSAGE_Allot_In
     */
    public static final Integer MESSAGE_ALLOT_IN = 21;


    public final static String ADMIN = "admin";


    public final static String USER_STATUS_NORMAL = "1";

    public final static String FILE_ADDR = "1";
    public final static String AUTO_BAK = "2";
    public final static String BAK_FILES = "3";
    public final static String FILE_PATH = "4";
    public final static String BAK_PATH = "5";
}

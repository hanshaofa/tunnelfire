package com.lkt.tunnelFire.web.plc.util;

import com.github.xingshuangs.iot.protocol.s7.enums.EPlcType;
import com.github.xingshuangs.iot.protocol.s7.serializer.S7Serializer;
import com.github.xingshuangs.iot.protocol.s7.service.S7PLC;
import com.lkt.tunnelFire.common.exception.BizException;
import com.lkt.tunnelFire.common.result.BizErrWrapper;
import com.lkt.tunnelFire.web.plc.plcBean.SewageBean;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.codec.binary.Hex;

import javax.xml.bind.SchemaOutputResolver;
import java.util.List;

/**
 * plc 控制工具类
 */
@Slf4j
public class S7PlcUtil {

    /**
     * 创建连接
     */
    public static S7PLC createConnect(String ip) {
        // 创建连接
        return new S7PLC(EPlcType.S200_SMART, ip);
    }


    /**
     * 关闭连接
     *
     * @param s7PLC
     */
    public static void closeConnect(S7PLC s7PLC) {
        if (s7PLC != null && s7PLC.checkConnected()) {
            // 关闭连接
            s7PLC.close();
        }
    }


    /**
     * 单地址读 vw区域数据
     *
     * @param s7PLC   s7PLC
     * @param address 地址
     */
    public static byte read(S7PLC s7PLC, String address) {
        // read byte
        try {
            return s7PLC.readByte(address);
        } catch (Exception e) {
            throw new BizException(new BizErrWrapper(1, "PLC读取失败"));
        }
    }

    /**
     * 单地址写 vw区域数据
     *
     * @param s7PLC   s7PLC
     * @param address 地址
     */
    public static void write(S7PLC s7PLC, String address, int data) {
        // read byte
        try {
            s7PLC.writeUInt16(address, data);
        } catch (Exception e) {
            throw new BizException(new BizErrWrapper(1, "PLC写入失败"));
        }
    }


    /**
     * 读取plc数据
     *
     * @param ip     plc的IP地址
     * @param tClass 要读取的类
     * @return T 读取的数据
     */
    public static <T> T readBean(String ip, Class<T> tClass) {
        S7PLC s7PLC = null;
        s7PLC = S7PlcUtil.createConnect(ip);
        try {
            S7Serializer s7Serializer = S7Serializer.newInstance(s7PLC);
            // 读取plc数据
            return s7Serializer.read(tClass);
        } catch (Exception e) {
            log.error("PLC读取数据异常", e);
        } finally {
            S7PlcUtil.closeConnect(s7PLC);
        }
        return null;
    }

    /**
     * V350.0	40100	排污启动	9位启动
     * V350.1	40100	排污停止	10位停止
     * V350.2	40100	排污远程	11位远程
     * V350.3	40100	稳压启动	12位启动
     * V350.4	40100	稳压停止	13位停止
     * V350.5	40100	稳压远程	14位远程
     */
    public static void main(String[] args) throws InterruptedException {

        String ip = "10.143.60.160";
        //  System.out.println(MainPumpUtil.readBean(ip));
        S7PLC s7PLC = S7PlcUtil.createConnect(ip);

        // startBampMain(s7PLC);
        //     endBampMain(s7PLC);
        // 手自动切换
        // SewagePumpUtil.switchAutoMode(ip);
        // StabilizPumpUtil.switchAutoMode(ip);
        // StabilizPumpUtil.setLowPressureValue(ip,0.1F);
        // SewagePumpUtil.setLowPressureValue(ip,0.06F);

        // System.out.println(SewagePumpUtil.readBean(ip));
        // System.out.println(StabilizPumpUtil.readBean(ip));
        // StabilizPumpUtil.switchManualMode(ip);
        // SewagePumpUtil.switchManualMode(ip);
        // startBampSe(s7PLC);
        // Thread.sleep(7 * 1000);
        // endBampSe(s7PLC);
        // startBampMain(s7PLC);

        //startBamp(s7PLC);
        // endBamp(s7PLC);
        // Thread.sleep(5 * 1000);
        // endBamp(s7PLC);
        // MainPumpUtil.switchAutoMode(ip);
        // MainPumpUtil.switchManualMode(ip);
        // 主泵启停
        startBampMain(s7PLC);
        // Thread.sleep(7 * 1000);
        // endBampMain(s7PLC);

        // s7PLC.writeUInt16("VW552",  1);
        // System.out.println(s7PLC.readUInt16("VW552"));

        // List<Boolean> booleans = s7PLC.readBoolean(
        //         "V262.0", "V262.1", "V262.2");
        // startBamp(s7PLC);
        // endBamp(s7PLC);

        // startBampSe(s7PLC);
        // endBampSe(s7PLC);
        // startBampDeep(s7PLC);
        // endBampDeep(s7PLC);
        // s7PLC.writeUInt16("VW602",1);
        // lbstartBampMain(s7PLC);
        // startBampSe(s7PLC);
        /*DeepWellBean deepWellBean = DeepWellPumpUtil.readBean(ip);
        System.out.println(deepWellBean);*/
        // startBampSe(s7PLC);
        // MainBean mainBean = MainPumpUtil.readBean(ip);
        // System.out.println(mainBean);


        //
        // endBamp(s7PLC);
        //.s7PLC.writeBoolean("v220.2", false);
        // s7PLC.writeBoolean("v220.2", true);
        // startBampMain(s7PLC);
        // endBampMain(s7PLC);
        // s7PLC.writeBoolean("v262.2", true);
        // startBampDeep(s7PLC);
        // endBampDeep(s7PLC);
        // Thread.sleep(5000);
        // endBampMain(s7PLC);
        /*Thread.sleep(10000);
        endBampDeep(s7PLC);*/
        // endBampDeep(s7PLC);
        /*StabilizPumpUtil.switchAutoMode(ip);*/
        // endBampSe(s7PLC);
        // List<Boolean> booleans = s7PLC.readBoolean("V350.0", "V350.1", "V350.2", "V350.3", "V350.4", "V350.5");
        // System.out.println(booleans);
        // 稳压停止

        // s7PLC.writeBoolean("V350.2", true);

        // 稳压启动
        // s7PLC.writeBoolean("V350.5", true);
        // s7PLC.writeBoolean("V350.2", true);
        // 7 false 亮灯 true 熄灯
        // s7PLC.writeBoolean("V350.5", false);
        // 稳压停止 7 true 亮灯  false  熄灯
        // s7PLC.writeBoolean("V350.3", false);
        // 6 true 亮灯  false  熄灯
        // s7PLC.writeBoolean("V350.2", true);

        // 排污停止 2 true 熄灯  false 亮灯
        // s7PLC.writeBoolean("V350.4", false);
        // s7PLC.writeBoolean("V350.0", true);

        // 排污启动 2 true 熄灯  false 亮灯
        // s7PLC.writeBoolean("V350.4", true);
        // s7PLC.writeBoolean("V350.0", true);
        // 稳压停止
        /*s7PLC.writeBoolean("V350.5", true);
        s7PLC.writeBoolean("V350.3", false);

        s7PLC.writeBoolean("V350.4", false);*/
        // 排污启动
        /*s7PLC.writeBoolean("V350.1", false);
        s7PLC.writeBoolean("V350.0", false);*/

        /*s7PLC.writeBoolean("V350.2", true);
        s7PLC.writeBoolean("V350.0", true);
        s7PLC.writeBoolean("V350.1", true);*/
       /* SewageBean sewageBean = SewagePumpUtil.readBean(ip);
        System.out.println(sewageBean);
        s7PLC.writeUInt16("VW552",  0);
        sewageBean = SewagePumpUtil.readBean(ip);
        System.out.println(sewageBean);
        System.out.println(s7PLC.readBoolean("VW552"));
        System.out.println(s7PLC.readUInt16("VW552"));*/


        // readV(ip);
    }

    private static void startBamp(S7PLC s7PLC) {
        s7PLC.writeBoolean("V350.5", true);
        s7PLC.writeBoolean("V350.2", true);
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        s7PLC.writeBoolean("V350.2", false);
        s7PLC.writeBoolean("V350.5", false);
    }

    private static void endBamp(S7PLC s7PLC) {
        s7PLC.writeBoolean("V350.5", true);
        s7PLC.writeBoolean("V350.3", true);
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        s7PLC.writeBoolean("V350.3", false);
        s7PLC.writeBoolean("V350.5", false);
    }

    private static void startBampSe(S7PLC s7PLC) {
        s7PLC.writeBoolean("V350.4", true);
        s7PLC.writeBoolean("V350.0", true);
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        s7PLC.writeBoolean("V350.0", false);
        s7PLC.writeBoolean("V350.4", false);
    }

    private static void endBampSe(S7PLC s7PLC) {
        s7PLC.writeBoolean("V350.4", true);
        s7PLC.writeBoolean("V350.1", true);
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        s7PLC.writeBoolean("V350.1", false);
        s7PLC.writeBoolean("V350.4", false);
    }

    /**
     * v262.0	40056	深井泵启动	9位启动
     * v262.1	40056	深井泵停止	10位停止
     * v262.2	40056	深井泵远程	11位远程
     *
     * @param s7PLC
     */
    private static void startBampDeep(S7PLC s7PLC) {
        s7PLC.writeBoolean("v262.2", true);
        s7PLC.writeBoolean("v262.0", true);
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        s7PLC.writeBoolean("v262.0", false);
        // s7PLC.writeBoolean("v262.2", false);
    }

    private static void endBampDeep(S7PLC s7PLC) {
        s7PLC.writeBoolean("v262.2", true);
        s7PLC.writeBoolean("v262.1", true);
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        s7PLC.writeBoolean("v262.1", false);
        s7PLC.writeBoolean("v262.2", false);
    }

    private static void startBampMain(S7PLC s7PLC) {
        s7PLC.writeBoolean("v220.2", true);
        s7PLC.writeBoolean("v220.0", true);
        try {
            Thread.sleep(3000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        s7PLC.writeBoolean("v220.0", false);
        s7PLC.writeBoolean("v220.2", false);
    }

    private static void endBampMain(S7PLC s7PLC) {
        s7PLC.writeBoolean("v220.2", true);
        s7PLC.writeBoolean("v220.1", true);
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        s7PLC.writeBoolean("v220.1", false);
        s7PLC.writeBoolean("v220.2", false);
    }


    public static void readV(String ip) {
        S7PLC s7PLC = S7PlcUtil.createConnect(ip);
        /**
         * V350.0	40100	排污启动	9位启动
         * V350.1	40100	排污停止	10位停止
         * V350.2	40100	排污远程	11位远程
         * V350.3	40100	稳压启动	12位启动
         * V350.4	40100	稳压停止	13位停止
         * V350.5	40100	稳压远程	14位远程
         */
        SewageBean sewageBean = SewagePumpUtil.readBean(ip);
        System.out.println(sewageBean);
        List<Boolean> booleans = s7PLC.readBoolean(
                "V350.0", "V350.1", "V350.2", "V350.3", "V350.4", "V350.5");
        byte[] bytes = s7PLC.readByte("V350.0", 1);
        byte b = s7PLC.readByte("V350.0");
        byte c = s7PLC.readByte("V350.1");
        byte d = s7PLC.readByte("V350.2");
        int i = s7PLC.readInt16("V350.0");
        int j = s7PLC.readInt16("V350.1");
        int k = s7PLC.readInt16("V350.2");
        System.out.println(Hex.encodeHexString(bytes));
        System.out.println(b);
        System.out.println(c);
        System.out.println(d);
        System.out.println(i);
        System.out.println(j);
        System.out.println(k);
        System.out.println(booleans);
        // List<Boolean> booleans = s7PLC.readBoolean("V220.0", "V220.1","V220.2");
        // System.out.println(booleans);

        // byte vByteData = s7PLC.readByte("V0");
        // System.out.println(vByteData);


        // s7PLC.writeBoolean("V220.2", true);
        // b = s7PLC.readBoolean("V220.2");
        // System.out.println(b);
        // s7PLC.writeBoolean("V220.2", false);
        s7PLC.close();
    }


}

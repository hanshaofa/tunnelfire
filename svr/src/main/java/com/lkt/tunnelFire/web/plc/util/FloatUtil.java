package com.lkt.tunnelFire.web.plc.util;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class FloatUtil {
    public static float roundToTwoDecimals(float number) {
        BigDecimal bd = new BigDecimal(Float.toString(number));
        bd = bd.setScale(2, RoundingMode.HALF_UP);
        return bd.floatValue();
    }

    public static float roundToOneDecimals(float number) {
        BigDecimal bd = new BigDecimal(Float.toString(number));
        bd = bd.setScale(1, RoundingMode.HALF_UP);
        return bd.floatValue();
    }
}

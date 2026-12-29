package com.ironhack.bigdecimal;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class BigDecimalOperations {

    /** Rounds to the nearest hundredth and returns a double. 4.2545 returns 4.25. */
    public static double roundToHundredth(BigDecimal number) {
        return number.setScale(2, RoundingMode.HALF_UP).doubleValue();
    }

    /** Reverses the sign and rounds to the nearest tenth. 1.2345 returns -1.2, -45.67 returns 45.7. */
    public static BigDecimal reverseSignAndRoundToTenth(BigDecimal number) {
        return number.negate().setScale(1, RoundingMode.HALF_UP);
    }
}

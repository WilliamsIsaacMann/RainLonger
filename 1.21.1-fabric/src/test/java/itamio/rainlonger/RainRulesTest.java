package itamio.rainlonger;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class RainRulesTest {

    @Test
    void multiplierScalesTheDuration() {
        assertEquals(36000, RainRules.extendedDuration(12000, 3.0, 0, 0));
        assertEquals(6000, RainRules.extendedDuration(12000, 0.5, 0, 0));
    }

    @Test
    void minAndMaxClamp() {
        assertEquals(20000, RainRules.extendedDuration(12000, 1.0, 20000, 0));
        assertEquals(5000, RainRules.extendedDuration(12000, 3.0, 0, 5000));
        assertEquals(8000, RainRules.extendedDuration(12000, 3.0, 1000, 8000));
    }

    @Test
    void zeroMaxMeansNoCapAndZeroBaseIsKept() {
        assertEquals(36000, RainRules.extendedDuration(12000, 3.0, 0, 0));
        assertEquals(0, RainRules.extendedDuration(0, 3.0, 1000, 0));
    }

    @Test
    void averageVanillaRainIsTheDefaultBase() {
        assertEquals(54000, RainRules.extendedDuration(RainRules.VANILLA_AVG_RAIN_TICKS, 3.0, 0, 0));
    }

    @Test
    void durationIsNeverEndlessByAccident() {
        assertEquals(RainRules.ENDLESS_TICKS, RainRules.extendedDuration(Integer.MAX_VALUE, 2.0, 0, 0));
    }
}

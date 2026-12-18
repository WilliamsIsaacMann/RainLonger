package itamio.rainlonger;

/** Pure weather-duration rules shared by every variant. */
public final class RainRules {
    /** Rain time used for "always rain" (about 3.4 years of ticks). */
    public static final int ENDLESS_TICKS = 1_000_000_000;
    /** Endless rain is topped up again once its remaining time drops below this. */
    public static final int ENDLESS_REFILL_BELOW = 1000;
    /** Average vanilla rain duration (uniform 12000-24000 ticks), used when the
     *  remaining time is not readable through the public API. */
    public static final int VANILLA_AVG_RAIN_TICKS = 18000;

    /** Raw JSON shape of rainlonger.json; null fields mean "use the default". */
    public static final class RawConfig {
        public Boolean enabled = Boolean.TRUE;
        public Double rain_multiplier = 3.0;
        public Integer min_rain_ticks = 0;
        public Integer max_rain_ticks = 0;
        public Boolean always_rain = Boolean.FALSE;
        public Boolean never_rain = Boolean.FALSE;
    }

    private RainRules() {
    }

    public static RawConfig defaultConfig() {
        return new RawConfig();
    }

    /**
     * Duration of a rain event that would last baseTicks. multiplier scales it,
     * minTicks is a floor (0 = none), maxTicks a cap (0 = none).
     */
    public static int extendedDuration(int baseTicks, double multiplier, int minTicks, int maxTicks) {
        if (baseTicks <= 0) {
            return baseTicks;
        }
        long duration = Math.round(baseTicks * Math.max(0.01, multiplier));
        if (minTicks > 0) {
            duration = Math.max(duration, minTicks);
        }
        if (maxTicks > 0) {
            duration = Math.min(duration, maxTicks);
        }
        return (int) Math.min(ENDLESS_TICKS, duration);
    }
}

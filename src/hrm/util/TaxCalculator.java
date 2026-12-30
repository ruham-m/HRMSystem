package hrm.util;

/**
 * Progressive income tax with a 7% pension deduction.
 * Mirrors the Ethiopian PIT brackets (ETB / month).
 */
public final class TaxCalculator {

    public static final double PENSION_RATE = 0.07;

    private TaxCalculator() {}

    public static double computeTax(double gross) {
        if (gross <= 600)    return 0.0;
        if (gross <= 1650)   return gross * 0.10 -   60.0;
        if (gross <= 3200)   return gross * 0.15 -  142.5;
        if (gross <= 5250)   return gross * 0.20 -  302.5;
        if (gross <= 7800)   return gross * 0.25 -  565.0;
        if (gross <= 10900)  return gross * 0.30 -  955.0;
        return                      gross * 0.35 - 1500.0;
    }

    public static double computePension(double gross) {
        return gross * PENSION_RATE;
    }

    public static double computeNet(double gross) {
        return gross - computeTax(gross) - computePension(gross);
    }
}

package hrm.model;

import hrm.util.TaxCalculator;

public class Salary {

    private double gross;
    private double allowance; // transport, housing, etc.

    public Salary() {}

    public Salary(double gross, double allowance) {
        this.gross     = gross;
        this.allowance = allowance;
    }

    public double getGross()     { return gross; }
    public void   setGross(double g) { this.gross = g; }

    public double getAllowance() { return allowance; }
    public void   setAllowance(double a) { this.allowance = a; }

    public double getTax()     { return TaxCalculator.computeTax(gross); }
    public double getPension() { return TaxCalculator.computePension(gross); }

    public double getNet() {
        return gross + allowance - getTax() - getPension();
    }
}

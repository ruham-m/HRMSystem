package hrm.model;

public class AnnualLeave {

    private int annualDays;   // total entitlement
    private int taken;        // days already taken

    public AnnualLeave() { this(20, 0); }

    public AnnualLeave(int annualDays, int taken) {
        this.annualDays = annualDays;
        this.taken      = taken;
    }

    public int getAnnualDays() { return annualDays; }
    public void setAnnualDays(int d) { this.annualDays = d; }

    public int getTaken() { return taken; }
    public void setTaken(int t) { this.taken = t; }

    public int getRemaining() { return Math.max(0, annualDays - taken); }

    public void take(int days) {
        if (days <= 0) return;
        if (days > getRemaining())
            throw new IllegalArgumentException(
                "Only " + getRemaining() + " day(s) available.");
        taken += days;
    }

    public void reset() { taken = 0; }
}

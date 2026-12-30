package hrm.model.persons;

import hrm.model.*;

import java.time.LocalDate;

/**
 * Concrete employee. Person → Employee is single inheritance.
 * Employee implements two interfaces — interface inheritance.
 */
public class Employee extends Person
        implements ISalaryCalculable, ILeaveTrackable {

    protected int id;
    protected LocalDate hireDate;
    protected String positionTitle;
    protected Salary salary;
    protected AnnualLeave leave;

    public Employee() {
        this.salary = new Salary();
        this.leave  = new AnnualLeave();
    }

    public Employee(int id, String fullName, LocalDate dob, Gender gender,
                    String education, int experienceYears,
                    LocalDate hireDate, String positionTitle,
                    Salary salary, AnnualLeave leave) {
        super(fullName, dob, gender, education, experienceYears);
        this.id            = id;
        this.hireDate      = hireDate;
        this.positionTitle = positionTitle;
        this.salary        = (salary != null) ? salary : new Salary();
        this.leave         = (leave  != null) ? leave  : new AnnualLeave();
    }

    public int getId()      { return id; }
    public void setId(int i){ this.id = i; }

    public LocalDate getHireDate()        { return hireDate; }
    public void      setHireDate(LocalDate d){ this.hireDate = d; }

    public String getPositionTitle()         { return positionTitle; }
    public void   setPositionTitle(String t) { this.positionTitle = t; }

    public Salary      getSalary() { return salary; }
    public void        setSalary(Salary s) { this.salary = s; }

    public AnnualLeave getLeave()  { return leave; }
    public void        setLeave(AnnualLeave l) { this.leave = l; }

    /** Default allowance percentage; subclasses override. */
    protected double allowanceRate() { return 0.10; }

    @Override public String getRole() { return "Employee"; }

    // -- ISalaryCalculable --
    @Override public double getGrossSalary() { return salary.getGross(); }
    @Override public double getTax()         { return salary.getTax(); }
    @Override public double getPension()     { return salary.getPension(); }

    @Override
    public double getNetSalary() {
        double bonus = salary.getGross() * allowanceRate();
        salary.setAllowance(bonus);
        return salary.getNet();
    }

    // -- ILeaveTrackable --
    @Override public int getAnnualLeaveDays() { return leave.getAnnualDays(); }
    @Override public int getLeaveTaken()      { return leave.getTaken(); }
    @Override public int getLeaveRemaining()  { return leave.getRemaining(); }
    @Override public void takeLeave(int days) { leave.take(days); }

    @Override
    public String toString() {
        return "[" + id + "] " + fullName + " — " + getRole();
    }
}

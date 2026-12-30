package hrm.model.persons;

import hrm.model.AnnualLeave;
import hrm.model.Gender;
import hrm.model.Salary;

import java.time.LocalDate;

/** Single inheritance: Manager extends Employee. */
public class Manager extends Employee {

    public Manager() { super(); }

    public Manager(int id, String fullName, LocalDate dob, Gender gender,
                   String education, int experienceYears,
                   LocalDate hireDate, String positionTitle,
                   Salary salary, AnnualLeave leave) {
        super(id, fullName, dob, gender, education, experienceYears,
              hireDate, positionTitle, salary, leave);
    }

    @Override protected double allowanceRate() { return 0.15; }

    @Override public String getRole() { return "Manager"; }
}

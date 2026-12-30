package hrm.model.persons;

import hrm.model.AnnualLeave;
import hrm.model.Gender;
import hrm.model.Salary;

import java.time.LocalDate;

/** Hierarchical inheritance from Employee. */
public class StaffWorker extends Employee {

    public StaffWorker() { super(); }

    public StaffWorker(int id, String fullName, LocalDate dob, Gender gender,
                       String education, int experienceYears,
                       LocalDate hireDate, String positionTitle,
                       Salary salary, AnnualLeave leave) {
        super(id, fullName, dob, gender, education, experienceYears,
              hireDate, positionTitle, salary, leave);
    }

    @Override protected double allowanceRate() { return 0.05; }

    @Override public String getRole() { return "StaffWorker"; }
}

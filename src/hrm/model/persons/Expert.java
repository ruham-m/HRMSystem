package hrm.model.persons;

import hrm.model.AnnualLeave;
import hrm.model.Gender;
import hrm.model.Salary;

import java.time.LocalDate;

/** Hierarchical inheritance from Employee. */
public class Expert extends Employee {

    public Expert() { super(); }

    public Expert(int id, String fullName, LocalDate dob, Gender gender,
                  String education, int experienceYears,
                  LocalDate hireDate, String positionTitle,
                  Salary salary, AnnualLeave leave) {
        super(id, fullName, dob, gender, education, experienceYears,
              hireDate, positionTitle, salary, leave);
    }

    @Override protected double allowanceRate() { return 0.18; }

    @Override public String getRole() { return "Expert"; }
}

package hrm.model.persons;

import hrm.model.AnnualLeave;
import hrm.model.Gender;
import hrm.model.Salary;

import java.time.LocalDate;

/** Multilevel inheritance: Director extends Manager extends Employee extends Person. */
public class Director extends Manager {

    public Director() { super(); }

    public Director(int id, String fullName, LocalDate dob, Gender gender,
                    String education, int experienceYears,
                    LocalDate hireDate, String positionTitle,
                    Salary salary, AnnualLeave leave) {
        super(id, fullName, dob, gender, education, experienceYears,
              hireDate, positionTitle, salary, leave);
    }

    @Override protected double allowanceRate() { return 0.25; }

    @Override public String getRole() { return "Director"; }
}

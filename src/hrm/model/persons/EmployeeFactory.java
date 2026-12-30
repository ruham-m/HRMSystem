package hrm.model.persons;

import hrm.model.AnnualLeave;
import hrm.model.Gender;
import hrm.model.Salary;

import java.time.LocalDate;

/** Builds the right Employee subclass from a role string. */
public final class EmployeeFactory {

    public static final String[] ROLES = {
        "Employee", "Manager", "Director",
        "TeamLeader", "StaffWorker", "Expert"
    };

    private EmployeeFactory() {}

    public static Employee create(String role,
                                  int id, String fullName, LocalDate dob,
                                  Gender gender, String education,
                                  int experienceYears, LocalDate hireDate,
                                  String positionTitle, Salary salary,
                                  AnnualLeave leave) {
        if (role == null) role = "Employee";
        switch (role) {
            case "Manager":     return new Manager(id, fullName, dob, gender, education,
                                        experienceYears, hireDate, positionTitle, salary, leave);
            case "Director":    return new Director(id, fullName, dob, gender, education,
                                        experienceYears, hireDate, positionTitle, salary, leave);
            case "TeamLeader":  return new TeamLeader(id, fullName, dob, gender, education,
                                        experienceYears, hireDate, positionTitle, salary, leave);
            case "StaffWorker": return new StaffWorker(id, fullName, dob, gender, education,
                                        experienceYears, hireDate, positionTitle, salary, leave);
            case "Expert":      return new Expert(id, fullName, dob, gender, education,
                                        experienceYears, hireDate, positionTitle, salary, leave);
            default:            return new Employee(id, fullName, dob, gender, education,
                                        experienceYears, hireDate, positionTitle, salary, leave);
        }
    }
}

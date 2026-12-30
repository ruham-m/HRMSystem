package hrm.model.persons;

import hrm.model.Gender;

import java.time.LocalDate;
import java.time.Period;

/** Abstract base class — used to demonstrate inheritance. */
public abstract class Person {

    protected String fullName;
    protected LocalDate dateOfBirth;
    protected Gender gender;
    protected String education;       // e.g. "BSc in Computer Science"
    protected int    experienceYears; // total work experience

    protected Person() {}

    protected Person(String fullName, LocalDate dob, Gender gender,
                     String education, int experienceYears) {
        this.fullName = fullName;
        this.dateOfBirth = dob;
        this.gender = gender;
        this.education = education;
        this.experienceYears = experienceYears;
    }

    public String   getFullName()        { return fullName; }
    public void     setFullName(String s){ this.fullName = s; }

    public LocalDate getDateOfBirth()        { return dateOfBirth; }
    public void      setDateOfBirth(LocalDate d){ this.dateOfBirth = d; }

    public int getAge() {
        if (dateOfBirth == null) return 0;
        return Period.between(dateOfBirth, LocalDate.now()).getYears();
    }

    public Gender getGender()        { return gender; }
    public void   setGender(Gender g){ this.gender = g; }

    public String getEducation()        { return education; }
    public void   setEducation(String e){ this.education = e; }

    public int  getExperienceYears()      { return experienceYears; }
    public void setExperienceYears(int y) { this.experienceYears = y; }

    /** Subclasses identify their role. */
    public abstract String getRole();
}

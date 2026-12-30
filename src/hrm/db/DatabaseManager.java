package hrm.db;

import hrm.model.AnnualLeave;
import hrm.model.Company;
import hrm.model.Gender;
import hrm.model.Salary;
import hrm.model.persons.Employee;
import hrm.model.persons.EmployeeFactory;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 * File-backed store. Mirrors the schema in schema.sql but uses pipe-
 * delimited text files so the project runs without a JDBC driver.
 *
 *   data/company.txt   — single line:
 *       name|vision|mission|objectives|values|motto
 *
 *   data/employees.txt — one line per employee:
 *       id|role|fullName|dob|gender|education|expYears|hireDate|
 *       positionTitle|gross|allowance|annualDays|leaveTaken
 */
public final class DatabaseManager {

    private static final Path DATA_DIR    = Paths.get("data");
    private static final Path COMPANY_FILE = DATA_DIR.resolve("company.txt");
    private static final Path EMP_FILE     = DATA_DIR.resolve("employees.txt");

    private static volatile boolean initialized = false;

    private DatabaseManager() {}

    public static synchronized void init() {
        if (initialized) return;
        try {
            if (!Files.exists(DATA_DIR)) Files.createDirectories(DATA_DIR);
            initialized = true;  // set before seeding so save* calls don't recurse
            if (!Files.exists(COMPANY_FILE)) seedCompany();
            if (!Files.exists(EMP_FILE))     seedEmployees();
        } catch (IOException e) {
            initialized = false;
            throw new RuntimeException("Cannot initialise data folder", e);
        }
    }

    // ---------- Company -----------------------------------------------------

    public static Company loadCompany() {
        init();
        try {
            String line = readSingleLine(COMPANY_FILE);
            Company c = new Company();
            if (line == null || line.isEmpty()) return c;
            String[] f = split(line, 6);
            c.setName(f[0]);
            c.setVision(f[1]);
            c.setMission(f[2]);
            c.setObjectives(f[3]);
            c.setValues(f[4]);
            c.setMotto(f[5]);
            return c;
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public static void saveCompany(Company c) {
        init();
        String line = join(
                c.getName(), c.getVision(), c.getMission(),
                c.getObjectives(), c.getValues(), c.getMotto());
        try {
            Files.write(COMPANY_FILE, line.getBytes(StandardCharsets.UTF_8));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    // ---------- Employees ---------------------------------------------------

    public static List<Employee> loadEmployees() {
        init();
        List<Employee> list = new ArrayList<>();
        try {
            for (String line : Files.readAllLines(EMP_FILE, StandardCharsets.UTF_8)) {
                if (line.trim().isEmpty()) continue;
                list.add(parseEmployee(line));
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        return list;
    }

    public static void saveEmployees(List<Employee> employees) {
        init();
        StringBuilder sb = new StringBuilder();
        for (Employee e : employees) sb.append(formatEmployee(e)).append('\n');
        try {
            Files.write(EMP_FILE, sb.toString().getBytes(StandardCharsets.UTF_8));
        } catch (IOException ex) {
            throw new RuntimeException(ex);
        }
    }

    // ---------- helpers -----------------------------------------------------

    private static Employee parseEmployee(String line) {
        String[] f = split(line, 13);
        int id            = parseInt(f[0]);
        String role       = f[1];
        String name       = f[2];
        LocalDate dob     = parseDate(f[3]);
        Gender gender     = Gender.from(f[4]);
        String education  = f[5];
        int exp           = parseInt(f[6]);
        LocalDate hire    = parseDate(f[7]);
        String posTitle   = f[8];
        double gross      = parseDouble(f[9]);
        double allowance  = parseDouble(f[10]);
        int annualDays    = (f[11].isEmpty() ? 20 : parseInt(f[11]));
        int leaveTaken    = parseInt(f[12]);

        return EmployeeFactory.create(role, id, name, dob, gender, education, exp,
                hire, posTitle, new Salary(gross, allowance),
                new AnnualLeave(annualDays, leaveTaken));
    }

    private static String formatEmployee(Employee e) {
        return join(
                String.valueOf(e.getId()),
                e.getRole(),
                e.getFullName(),
                e.getDateOfBirth() == null ? "" : e.getDateOfBirth().toString(),
                e.getGender() == null ? "" : e.getGender().name(),
                e.getEducation(),
                String.valueOf(e.getExperienceYears()),
                e.getHireDate() == null ? "" : e.getHireDate().toString(),
                e.getPositionTitle(),
                String.valueOf(e.getSalary().getGross()),
                String.valueOf(e.getSalary().getAllowance()),
                String.valueOf(e.getLeave().getAnnualDays()),
                String.valueOf(e.getLeave().getTaken()));
    }

    private static String join(String... parts) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < parts.length; i++) {
            if (i > 0) sb.append('|');
            sb.append(parts[i] == null ? "" : parts[i].replace("|", "/").replace("\n", " "));
        }
        return sb.toString();
    }

    private static String[] split(String line, int expected) {
        String[] f = line.split("\\|", -1);
        if (f.length < expected) {
            String[] padded = new String[expected];
            for (int i = 0; i < expected; i++) padded[i] = i < f.length ? f[i] : "";
            return padded;
        }
        return f;
    }

    private static int parseInt(String s) {
        try { return Integer.parseInt(s.trim()); } catch (Exception e) { return 0; }
    }
    private static double parseDouble(String s) {
        try { return Double.parseDouble(s.trim()); } catch (Exception e) { return 0.0; }
    }
    private static LocalDate parseDate(String s) {
        if (s == null || s.trim().isEmpty()) return null;
        try { return LocalDate.parse(s.trim()); } catch (Exception e) { return null; }
    }

    private static String readSingleLine(Path p) throws IOException {
        if (!Files.exists(p)) return "";
        List<String> ls = Files.readAllLines(p, StandardCharsets.UTF_8);
        return ls.isEmpty() ? "" : ls.get(0);
    }

    private static void seedCompany() throws IOException {
        Company c = new Company();
        c.setName("ABC Corporation");
        c.setVision("To be the leading service provider in the region.");
        c.setMission("Deliver outstanding value through innovation and people.");
        c.setObjectives("1) Grow revenue 15% YoY  2) Expand to 3 new cities  3) Train 100 staff");
        c.setValues("Integrity, Teamwork, Excellence, Customer-first");
        c.setMotto("People. Purpose. Progress.");
        saveCompany(c);
    }

    private static void seedEmployees() throws IOException {
        List<Employee> seed = new ArrayList<>();
        seed.add(EmployeeFactory.create("Director", 1, "Abebe Bekele",
                LocalDate.of(1975, 3, 12), Gender.MALE,
                "MBA, Strategic Management", 22,
                LocalDate.of(2005, 1, 1), "Managing Director",
                new Salary(25000, 0), new AnnualLeave(30, 4)));
        seed.add(EmployeeFactory.create("Manager", 2, "Sara Tesfaye",
                LocalDate.of(1985, 7, 4), Gender.FEMALE,
                "BSc Accounting", 15,
                LocalDate.of(2010, 6, 15), "Finance Manager",
                new Salary(14000, 0), new AnnualLeave(25, 2)));
        seed.add(EmployeeFactory.create("TeamLeader", 3, "Daniel Hailu",
                LocalDate.of(1990, 11, 20), Gender.MALE,
                "BSc Software Engineering", 9,
                LocalDate.of(2016, 9, 1), "Dev Team Lead",
                new Salary(9500, 0), new AnnualLeave(22, 5)));
        seed.add(EmployeeFactory.create("Expert", 4, "Hanna Mulu",
                LocalDate.of(1992, 2, 18), Gender.FEMALE,
                "MSc Data Science", 7,
                LocalDate.of(2018, 4, 10), "Senior Analyst",
                new Salary(11000, 0), new AnnualLeave(22, 0)));
        seed.add(EmployeeFactory.create("StaffWorker", 5, "Yonas Girma",
                LocalDate.of(1998, 5, 30), Gender.MALE,
                "Diploma in Logistics", 3,
                LocalDate.of(2022, 2, 1), "Store Keeper",
                new Salary(3500, 0), new AnnualLeave(20, 1)));
        saveEmployees(seed);
    }
}

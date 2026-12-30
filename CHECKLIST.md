# Project Checklist

## Part 1 — Guessing Game (multilevel)

- [x] Generate random number between 1 and 1000
- [x] GUI components for user interaction
  - [x] Input field for the guess
  - [x] "Guess" button
  - [x] Hint label (too high / too low / very close / close / far)
  - [x] Retry / Replay button
  - [x] Difficulty selector (Easy / Medium / Hard)
  - [x] Guesses-left and guesses-used counters
- [x] Multilevel complexity (Easy = 15, Medium = 10, Hard = 7 max guesses)
- [x] Count and limit the guesses (0 to max)
- [x] Lose game and notify the player when the limit is reached
- [x] Warn the player about remaining guesses (highlighted when low)
- [x] Award system on win
  - [x] Excellent — 1st guess
  - [x] Very Good — 2nd guess
  - [x] Good — 3rd guess
  - [x] Satisfactory — 4th
  - [x] Nice — 5th
  - [x] Fine — 6th
  - [x] OK — 7th
  - [x] Lucky — beyond
- [x] Icons, images, foreground/background colors

## Part 2 — HRM System for "ABC"

### a. OOP Design

- [x] `Person` (abstract base) — name, DOB, age, gender, education, work experience
- [x] `Employee` extends `Person` — id, position, hire date, annual leave, salary
- [x] `Manager` extends `Employee`  (single inheritance)
- [x] `Director` extends `Manager`  (multilevel inheritance)
- [x] `TeamLeader` extends `Employee`  (hierarchical inheritance)
- [x] `StaffWorker` extends `Employee`  (hierarchical inheritance)
- [x] `Expert` extends `Employee`  (hierarchical inheritance)
- [x] Interfaces: `ISalaryCalculable`, `ILeaveTrackable` (interface inheritance)
- [x] Packages
  - [x] `hrm.model` (Company, Salary, AnnualLeave, interfaces)
  - [x] `hrm.model.persons` (Person hierarchy)
  - [x] `hrm.db` (DatabaseManager, schema.sql)
  - [x] `hrm.service` (EmployeeService, CompanyService)
  - [x] `hrm.ui` (panels and frames)
  - [x] `hrm.util` (TaxCalculator)

### b. Java GUI Application

- [x] Menu bar (File, Employees, Company, Salary, Leave, Help)
- [x] Event-driven interface with Nimbus look-and-feel
- [x] Insert / Display / Modify / Delete (CRUD) for Employees
- [x] Company information CRUD (objectives, vision, mission, values, mottos)
- [x] Salary management (gross, tax, pension, net) with progressive tax
- [x] Annual leave management

### c. Database Schema

- [x] `schema.sql` with tables for company_info, employees, salaries, leaves
- [x] File-based persistence used at runtime so the project runs with **no external JAR needed**
- [x] Schema documented for use with SQLite / MySQL / PostgreSQL

### d. Visual Polish (+ points)

- [x] Icons on menus and buttons (built-in Swing icons + custom drawn icons)
- [x] Foreground / background color scheme (navy + gold + cream)
- [x] Banner header
- [x] Striped tables, hover effects, status bar

## How to Run

See `README.md` for compile/run instructions on Windows.

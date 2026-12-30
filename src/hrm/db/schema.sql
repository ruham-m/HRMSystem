-- ============================================================
--  HRM SYSTEM — Relational schema for "ABC" Company
--  ANSI SQL: runs on SQLite, MySQL and PostgreSQL with no edit.
-- ============================================================

DROP TABLE IF EXISTS leave_request;
DROP TABLE IF EXISTS salary;
DROP TABLE IF EXISTS employee;
DROP TABLE IF EXISTS company_info;

-- ---- Company / organisational info -------------------------
CREATE TABLE company_info (
    id          INTEGER PRIMARY KEY,
    name        VARCHAR(120) NOT NULL,
    vision      TEXT,
    mission     TEXT,
    objectives  TEXT,
    values_text TEXT,
    motto       TEXT
);

-- ---- Employee master ---------------------------------------
-- role models the company structure (Manager, Director, ...).
CREATE TABLE employee (
    id               INTEGER PRIMARY KEY,
    full_name        VARCHAR(120) NOT NULL,
    date_of_birth    DATE,
    gender           VARCHAR(10),
    education        VARCHAR(200),
    experience_years INTEGER DEFAULT 0,
    hire_date        DATE,
    position_title   VARCHAR(120),
    role             VARCHAR(20) NOT NULL
                     CHECK (role IN ('Employee','Manager','Director',
                                     'TeamLeader','StaffWorker','Expert'))
);

-- ---- Salary (1:1 with employee) ----------------------------
CREATE TABLE salary (
    employee_id  INTEGER PRIMARY KEY,
    gross        DECIMAL(12,2) NOT NULL DEFAULT 0,
    allowance    DECIMAL(12,2) NOT NULL DEFAULT 0,
    -- tax, pension and net are derived in code (TaxCalculator)
    -- but we store them for reporting snapshots.
    tax          DECIMAL(12,2),
    pension      DECIMAL(12,2),
    net          DECIMAL(12,2),
    FOREIGN KEY (employee_id) REFERENCES employee(id) ON DELETE CASCADE
);

-- ---- Annual leave (1:N — multiple requests per employee) ---
CREATE TABLE leave_request (
    id           INTEGER PRIMARY KEY,
    employee_id  INTEGER NOT NULL,
    annual_days  INTEGER NOT NULL DEFAULT 20,
    days_taken   INTEGER NOT NULL DEFAULT 0,
    note         VARCHAR(255),
    FOREIGN KEY (employee_id) REFERENCES employee(id) ON DELETE CASCADE
);

-- ---- Seed example data -------------------------------------
INSERT INTO company_info (id, name, vision, mission, objectives, values_text, motto)
VALUES (1, 'ABC Corporation',
        'To be the leading service provider in the region.',
        'Deliver outstanding value through innovation and people.',
        '1) Grow revenue 15% YoY  2) Expand to 3 new cities  3) Train 100 staff',
        'Integrity, Teamwork, Excellence, Customer-first',
        'People. Purpose. Progress.');

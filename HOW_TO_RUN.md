# How to Run the Project

Hi! This folder contains **two Java Swing applications**:

1. **GuessingGame** — a multilevel number-guessing game (1–1000) with awards.
2. **HRMSystem** — an HR management system for "ABC" company, with employees, salaries, leaves, and company info.

No database server, no Maven, no external library. Just Java.

---

## 1. Install Java (only once)

You need **Java JDK 8 or newer**. Open Command Prompt (`Win + R`, type `cmd`, press Enter) and run:

```
java -version
javac -version
```

If both commands print a version number (e.g. `21.0.2`), skip to step 2.

If one or both say "not recognized":

1. Download a JDK from <https://adoptium.net/> (pick the **Temurin** installer for Windows x64).
2. Run the installer and **tick "Set JAVA_HOME" and "Add to PATH"**.
3. Close and reopen Command Prompt, then re-run `java -version` to confirm.

---

## 2. Unzip the project

Right-click the zip → **Extract All…** → pick a location like your Desktop.
You should end up with a folder called `Ruhamas_project` that contains:

```
Ruhamas_project/
├── README.md
├── HOW_TO_RUN.md     <-- this file
├── CHECKLIST.md
├── GuessingGame/
│   ├── src/
│   ├── build.bat     <-- compiles the game
│   └── run.bat       <-- builds (if needed) and launches the game
└── HRMSystem/
    ├── src/
    ├── build.bat     <-- compiles the HRM app
    └── run.bat       <-- builds (if needed) and launches the HRM app
```

---

## 3. Run the Guessing Game

**The easy way:**
Open the `GuessingGame` folder in Explorer and **double-click `run.bat`**.
The first time it runs it will compile the code (takes 2–3 seconds) and then
the game window opens.

**From Command Prompt:**

```
cd path\to\Ruhamas_project\GuessingGame
run.bat
```

### What to try inside the game
- Pick a difficulty (Easy = 15 guesses, Medium = 10, Hard = 7).
- Type a number between 1 and 1000 and press **Enter** (or click **Guess**).
- The hint tells you "Try higher / lower" and how close you are.
- The "Guesses left" chip warns you when you are running out.
- Win on the 1st guess → **Excellent!** 2nd → Very Good, 3rd → Good, and so on.
- **F2** restarts a new round. The Replay button does the same.

---

## 4. Run the HRM System

**Double-click `HRMSystem\run.bat`** (or `cd HRMSystem && run.bat`).

The first launch creates a `data/` folder next to the .bat files with two
text files (`company.txt`, `employees.txt`). The app seeds them with a demo
company and 5 sample employees so every screen has something to show.

### What's inside
- **File menu** → Refresh all, Exit.
- **Employees menu** → table of staff at the top, edit form at the bottom.
  - Click a row to load it into the form.
  - **New** clears the form for a fresh entry.
  - **Save** inserts (if empty ID) or updates the selected employee.
  - **Delete** removes the selected row.
  - **Role** controls which class is instantiated (Manager, Director,
    TeamLeader, StaffWorker, Expert, or generic Employee) — each role
    gives a different allowance/bonus rate.
- **Company menu** → edit name, vision, mission, objectives, values, motto.
- **Salary menu** → read-only report: gross, tax, pension, allowance, net,
  with totals at the bottom. Tax uses progressive brackets.
- **Leave menu** → annual leave per employee, with **Take leave** and
  **Reset taken** buttons.

---

## 5. Where is the database design?

The relational schema is in **`HRMSystem/src/hrm/db/schema.sql`**.
It is plain ANSI SQL and runs unchanged on SQLite, MySQL, or PostgreSQL.
At runtime the app uses a small file-backed store (`data/*.txt`) so the
project runs on a fresh machine with no JDBC driver to install — the SQL
file is the design deliverable.

---

## 6. Troubleshooting

| Problem | Fix |
| --- | --- |
| `'java' is not recognized` | Java isn't installed or isn't on PATH — repeat step 1. |
| The .bat window flashes and closes | Run it from Command Prompt instead so the error stays visible. |
| `BUILD FAILED` in the .bat output | Make sure `javac -version` works. Some JREs only ship the runtime; you need the **JDK**. |
| Employee changes don't stick | Look for the `data/` folder next to `run.bat`. Delete it to reset to the seeded sample data. |
| Want to start over fresh | Delete the `out/` folder and the `data/` folder, then run `run.bat` again. |

---

Built with Java Swing — Nimbus look-and-feel, custom-drawn icons, navy + gold + cream colour scheme.
Enjoy!

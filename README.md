# Ruhama's Project — Java GUI Workspace

Two complete Java Swing applications in one folder.

```
Ruhama's_project/
├── CHECKLIST.md           <- progress tracker (everything ticked)
├── README.md              <- this file
├── GuessingGame/          <- Part 1: multilevel guessing game
│   ├── src/guessinggame/
│   ├── build.bat
│   └── run.bat
└── HRMSystem/             <- Part 2: HRM application
    ├── src/hrm/...
    ├── build.bat
    └── run.bat
```

## Requirements

- JDK 8 or newer on the PATH (`java -version` should work).
- That is the only requirement. No external JARs, no database server.

## Run the Guessing Game

Double-click `GuessingGame/run.bat` or, from a terminal:

```
cd GuessingGame
build.bat
run.bat
```

## Run the HRM System

Double-click `HRMSystem/run.bat` or:

```
cd HRMSystem
build.bat
run.bat
```

The HRM app persists its data into `HRMSystem/data/*.txt` files.
First launch seeds a demo company and a few sample employees so every screen
shows something.

## Database

`HRMSystem/src/hrm/db/schema.sql` contains the relational schema that satisfies
requirement (c). It is plain ANSI SQL and runs unchanged on SQLite, MySQL, or
PostgreSQL. The Java app itself uses a small file-backed store
(`hrm.db.DatabaseManager`) so the project runs on a fresh machine with no
driver to install — but the schema file is what to submit as the
"database design" deliverable.

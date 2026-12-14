# Student Management System (Java)

A console-based CRUD project demonstrating core Java programming concepts. It stores student records locally in `students.txt`, so records remain available after the application closes.

## Features
- Add, view, search, update, and delete student records
- Prevent duplicate student IDs
- Validate required fields and numeric IDs
- Sort records by student name
- Persist data using Java file I/O
- Use Java Collections (`ArrayList`) and Stream API (`filter`, `sorted`, `collect`)

## Concepts demonstrated
- Object-oriented programming: classes, objects, encapsulation
- Collections Framework
- Stream API and lambda expressions
- File handling with `java.nio.file`
- Exception handling and input validation

## Requirements
- JDK 17 or later
- Terminal / Command Prompt

## Run on Windows (PowerShell)
Open PowerShell in the project folder and run:

```powershell
javac -d out src\Student.java src\StudentManager.java src\Main.java
java -cp out Main
```

## Run on Linux / macOS
```bash
javac -d out src/Student.java src/StudentManager.java src/Main.java
java -cp out Main
```

The first run creates `students.txt` in the current working directory after a record is added.

## Suggested test
1. Add ID `101`, name `Aarav Sharma`, email `aarav@example.com`, course `CSE`.
2. Add ID `102`, name `Riya Verma`, email `riya@example.com`, course `IT`.
3. View all students and search for `Aarav`.
4. Update student `102`, then delete student `101`.
5. Exit and restart the program to verify persistence.

## Important
This is a learning/demo project, not a production student information system. It does not include authentication, role-based access, encryption, or a database. Only describe features you have personally run and verified.

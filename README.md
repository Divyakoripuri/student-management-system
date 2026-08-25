# Student Management System

A beginner-friendly Java console project using SQLite. It does not require MySQL, MySQL Workbench, or any separate database server.

## Requirements

- JDK 17 or newer
- Maven 3.9 or newer
- VS Code with the Extension Pack for Java (recommended)

Check the installations in PowerShell:

```powershell
java -version
mvn -version
```

## Run the project

1. Open PowerShell.
2. Move into the project folder:

```powershell
cd C:\Users\Admin\Downloads\student-management-system
```

3. Compile the project and download its SQLite dependency:

```powershell
mvn clean compile
```

4. Start the application:

```powershell
mvn exec:java
```

You can also press `Ctrl+F5` in VS Code and select **Run Student Management System**. The project is configured to use the integrated terminal, which is required because this application reads typed input.

5. Use the menu. Choose `1` to add a student. The application then shows prompts for `Name`, `Email`, `Course`, and `Age`. Choose `2` to list students, `3` to search, `4` to update, `5` to delete, and `0` to exit.

The first run creates `students.db` automatically in the project folder. This file is the database; do not edit it manually. Delete it only when you want to reset all data.

## Open in VS Code

1. Open VS Code.
2. Select **File > Open Folder**.
3. Choose `C:\Users\Admin\Downloads\student-management-system`.
4. Install **Extension Pack for Java** if VS Code suggests it.
5. Open `Main.java` and press the Run button, or use the Maven commands above in the VS Code terminal.

## Project structure

```text
student-management-system/
|-- pom.xml
|-- README.md
`-- src/main/java/com/example/studentmanagement/
    |-- Main.java
    |-- Student.java
    |-- Database.java
    `-- StudentDAO.java
```

- `Student.java`: holds one student's data.
- `Database.java`: opens SQLite and creates the `students` table.
- `StudentDAO.java`: contains database CRUD operations.
- `Main.java`: displays the menu, reads input, validates it, and calls the DAO.
- `pom.xml`: tells Maven to use Java 17 and downloads the SQLite JDBC driver.

## Database table

The application creates this table:

```sql
CREATE TABLE students (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    name TEXT NOT NULL,
    email TEXT NOT NULL UNIQUE,
    course TEXT NOT NULL,
    age INTEGER NOT NULL
);
```

## Reset the application

Exit the application, then run:

```powershell
Remove-Item .\students.db
mvn exec:java
```

This removes all saved students and creates an empty database on the next start.

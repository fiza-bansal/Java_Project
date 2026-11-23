# Algo Arena – Java + MySQL Console Project

## Requirements
- JDK 17 or later
- MySQL Server and MySQL Workbench
- Maven 3.8+
- `javac` and `java` available on PATH (used by the code runner)

## Setup
1. Open MySQL Workbench and execute `database/schema.sql`.
2. Edit `src/resources/database.properties`; set your MySQL username and password.
3. From the project folder, run `mvn clean compile`.
4. Start the application with `mvn exec:java`.

## Java class count
There are exactly 30 Java source files / top-level types:
- main: Main (1)
- model: User, Admin, Problem, TestCase, Submission, UserProgress, LeaderboardEntry, SubmissionStatus, Difficulty (9)
- dao: DBConnection, UserDAO, ProblemDAO, TestCaseDAO, SubmissionDAO, ProgressDAO (6)
- service: AuthService, UserService, ProblemService, CodeRunner, SubmissionService, ProgressService, LeaderboardService (7)
- util: InputHelper, PasswordUtil, JavaFileManager, OutputComparator, ValidationUtil (5)
- exception: AuthenticationException, DatabaseException (2)

## Important code-runner limitation
Submitted programs must use `public class Main` and read input from standard input (`Scanner` or `BufferedReader`). The local Java runner compiles and launches submitted source in a child process with a basic time limit. It is NOT an OS-level sandbox. Only run code you trust; do not expose this application as a public code execution server.

## Team split
- Member 1: database/schema.sql, DBConnection.java, DAO classes and SQL testing.
- Member 2: Main.java, User/Auth services, Problem browsing and model classes.
- Member 3: CodeRunner.java, SubmissionService.java, progress/history/leaderboard services.

## Current prototype scope
Registration/login, problem browsing/search, Java submission, test-case comparison, submission history, XP tracking and leaderboard are implemented as the initial console prototype. Review and extend the project with your team before final submission.

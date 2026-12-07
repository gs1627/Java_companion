# Java Resource Companion

A beginner-friendly, menu-driven Java application based on the **12 experiments** in the uploaded *OOP with Java Laboratory (BCS306A), Academic Year 2026-27* manual.

The project gives each laboratory concept a small practical context and adds clear prompts, confirmations and result messages. The underlying Java concepts are retained.

## Project structure

- `JavaResourceCompanion.java` — central terminal menu and shared input helpers.
- `Program1.java` to `Program12_*.java` — the 12 experiment modules.
- `mypack/MyClass.java` — package example for Experiment 10.
- `index.html` and `style.css` — static frontend introduction made with HTML and CSS only.
- `run.bat` — Windows compile-and-run helper.

## Important: how the frontend and Java application work

The HTML/CSS website is a **static project frontend**. Open `index.html` in a browser to view the introduction, practical-task cards and setup instructions.

The working companion is the Java terminal application. HTML and CSS by themselves cannot call Java methods or execute the experiment programs. This version intentionally does not include a Java web server, Spring Boot, JavaScript, React or a database.

## Requirements

- JDK 8 or later.
- A terminal / Command Prompt.
- A web browser to view `index.html`.

## View the website

Open `index.html` in your browser (double-click it, or right-click and choose Open with your browser).

## Run the Java companion from the terminal

Open a terminal in this project folder.

### Windows Command Prompt / PowerShell

```powershell
javac -d out *.java mypack\*.java
java -cp out JavaResourceCompanion
```

Or double-click `run.bat`.

### macOS / Linux

```bash
javac -d out *.java mypack/*.java
java -cp out JavaResourceCompanion
```

## Run a single experiment

Compile all files first using the command above. Then run a module directly. For example:

```bash
java -cp out Program2_Stack
java -cp out Employee
java -cp out Program9_UserDefinedException
```

Experiment 1 also accepts matrix size `N` as a command-line argument, as specified in the lab manual:

```bash
java -cp out Program1 2
```

If no argument is supplied, it asks for the matrix size interactively.

## Practical task mapping

| Manual experiment | Companion task | Java concept retained |
|---|---|---|
| 1. Matrix addition | Combine quantities from two warehouses | 2D arrays and nested loops |
| 2. Stack | Record / undo action IDs | Fixed-size integer array, `push`, `pop`, `display` |
| 3. Employee | Employee salary manager | Class, private fields, constructor, `raiseSalary` |
| 4. MyPoint | Coordinate distance helper | Constructors, `setXY`, `getXY`, `toString`, overloaded `distance` |
| 5. Shape | Shape drawing demonstration | Inheritance, overriding and polymorphism |
| 6. Abstract Shape | Area and perimeter calculator | Abstract class and abstract methods |
| 7. Resizable | Rectangle layout resizer | Interface implementation |
| 8. Inner class | Customer profile and contact details | Outer and inner classes |
| 9. Custom exception | Safe division utility | Custom exception, `try`, `throw`, `catch`, `finally` |
| 10. Package | Shared package utility | `mypack` package and import |
| 11. Runnable | Background service tasks | `Runnable`, `Thread`, `sleep`, `join` |
| 12. MyThread | Concurrent worker demonstration | `extends Thread`, `super`, `start`, `run` |

## About the modifications

The original manual's class concepts, method ideas and experiment sequence are retained. Small additions make the examples easier to use as a companion application:

- Friendly task introductions and input prompts.
- A common menu that calls each experiment.
- Basic input checking for invalid numbers and dimensions.
- Short completion messages and practical labels.
- `run(Scanner sc)` methods so the main menu can launch experiments without creating multiple scanners.
- Experiment 1 supports command-line `N` and interactive `N` when launched from the companion.

These are instructional/contextual additions, not AI features. The practical contexts are demonstrations, not full inventory, HR, GPS or service-management systems.

## Suggested demonstration flow

1. Open `index.html` to introduce the project.
2. Run `run.bat` or use the terminal commands.
3. Select an experiment from the Java main menu.
4. Follow the prompts and discuss the Java concept used.
5. Return to the menu and select another task.

## Notes for the lab demonstration

- Thread output order can vary; this is expected for concurrent execution.
- The stack intentionally stores at most 10 integers, as in the manual.
- Experiment 10 needs the `mypack` folder to remain in the project structure while compiling.
- The coordinate distance is in abstract coordinate units, not real GPS distance.
- The inventory example adds matching matrix positions; it is a simple demonstration scenario, not a complete stock-management system.

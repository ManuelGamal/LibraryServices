# Library Services

CSE336s Software Design Patterns · Fall 2026 · Scenario A (Library Services)

**Team ID**: [enter team ID]

**Team members**:

| Name | Student ID | Part |
| --- | --- | --- |
| Manuel Gamal Aziz | 2300526 | Strategy and Observer |
| Beshoy Zaki Farouk | 2300069 | Facade |
| Mark Sameh Maher | 2301079 | Command |
| Maria Samy Ibrahim | 2300812 | State |
| George Wanis Ayed | 2300280 | MVC (Main, view, controller) |

**Java version**: JDK 17 or later

A Java console program for a campus library. It registers members, adds and searches catalog items, and handles loans and reservations. The last change can be undone. All data is kept in memory while the program runs.

## Run in Apache NetBeans

1. Open the `LibraryServices` folder with **File → Open Project** (it is a Java with Ant project).
2. Choose **Run Project** (F6) to use the menu. Type each answer on its own line in the Output window.
3. To replay the demonstration, pick the **Demo** configuration in the toolbar and run again. Switch back to `<default config>` for normal use.

## Run from a terminal

```text
ant clean jar
java -jar dist/LibraryServices.jar
java -jar dist/LibraryServices.jar --demo
```

`ant demo` builds and runs the demonstration. The main class is `library.Main`.

## Code layout

| Package | MVC part | Classes |
| --- | --- | --- |
| `library` | | `Main` |
| `library.view` | View | `ConsoleView` |
| `library.controller` | Controller | `LibraryController`, `Command`, the 10 concrete commands and `NoCommand` |
| `library.model` | Model | `LibraryFacade`, `Library`, `Member`, `LibraryItem`, `ItemSnapshot`, `Loan`, the policy, observer and state classes |

## Circulation rules

- Students keep an item for 7 days and staff for 14 days.
- An item on loan can have one reservation. When it is returned it becomes `HELD` for that member, who gets a notice. Only that member can collect it or cancel the hold. Canceling a hold makes the item `AVAILABLE` again.
- `U` undoes the last successful change (options 1, 2, 4, 5, 6 and 7), one step only. Rejected requests and options that only show information do not affect it. The notices and the log keep the original entry and add an "undone" one.
- Member and item IDs must be unique. A search matches any part of an ID or title, ignoring case. A blank search lists the whole catalog.

## Demonstration sequence

The Demo configuration feeds these answers into the same menu a user would use, and fixes the date to 10 December 2026 so the due dates are always the same. **blank** means press Enter.

| Option | Inputs | Expected result | Pattern shown |
| --- | --- | --- | --- |
| 1 | `S1`, `Maya`, `STUDENT` | Student registered | Command, Facade |
| 1 | `F1`, `Omar`, `STAFF` | Staff member registered | Command, Facade |
| 1 | `S2`, `Lina`, `STUDENT` | Second student registered | |
| 2 | `B1`, `Design Patterns`, `BOOK` | Book added, `AVAILABLE` | |
| 2 | `R1`, `Campus Handbook`, `REFERENCE` | Reference item added | |
| 3 | **blank** | Both items listed | |
| 3 | `handbook` | Only R1 found | |
| 4 | `S1`, `B1` | Loan due 2026-12-17 | Strategy (7 days) |
| 4 | `F1`, `B1` | Error: B1 is already on loan | State |
| 6 | `F1`, `B1` | Reservation placed | State |
| 7 | `F1`, `B1` | Reservation canceled | |
| 6 | `F1`, `B1` | Reservation placed again | |
| 5 | `S1`, `B1` | Return accepted, B1 held for F1 | State, Observer |
| U | none | Return undone, B1 is `BORROWED` again | Command (undo) |
| 8 | none | S1's loan is back, still due 2026-12-17 | |
| 5 | `S1`, `B1` | Return accepted again, B1 held for F1 | State, Observer |
| 3 | `B1` | B1 shows `HELD` | State |
| 8 | none | No current loans | |
| 9 | `F1` | F1's notices, ending with "Hold ready for B1." | Observer (member notices) |
| 4 | `S2`, `B1` | Error: B1 is held for another member | State |
| 4 | `F1`, `B1` | Loan due 2026-12-24 | Strategy (14 days) |
| 8 | none | F1's loan listed | |
| 5 | `F1`, `B1` | Return accepted | |
| 5 | `F1`, `B1` | Error: B1 is not on loan | State |
| 3 | **blank** | Both items `AVAILABLE` | |
| 10 | none | Activity log of every loan and reservation change, including the undo | Observer (audit log) |
| 0 | none | Exit | |

Options 1 to 10 go through `LibraryController` (MVC controller and Command invoker), which runs a concrete command. For `U` it calls `undo()` on the last command that changed something. The command reads the input from `ConsoleView` (MVC view) and calls one method of `LibraryFacade` (Facade over the model).

## Project documents

- [UML class diagram](docs/UML-Class-Diagram.pdf)
- [Design report](docs/Design-Report.pdf)

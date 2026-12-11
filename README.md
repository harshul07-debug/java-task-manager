# Task Manager (Java console app)

A small to-do list you run in the terminal. Tasks are saved to `tasks.txt`, so they are still there next time. No libraries, no build tool; only Java 17 or newer.

## Run it

```bash
cd src
javac *.java
java Main
```

## Menu

| Choice | What it does |
|---|---|
| 1 | Show all tasks (`[x]` means done) |
| 2 | Add a task |
| 3 | Mark a task done by id |
| 4 | Delete a task by id |
| 5 | Quit |

## Files (read them in this order)

| File | Job | Concepts |
|---|---|---|
| `Task.java` | One to-do item | class, fields, constructor, getters, `toString` |
| `TaskManager.java` | Keeps the list and saves it to `tasks.txt` | `ArrayList`, loops, file I/O, `try/catch` |
| `Main.java` | The menu | `Scanner`, `switch`, input checking |

## One-day study plan

- **Hour 1:** run the app and try every menu option; open `tasks.txt` to see what was saved.
- **Hours 2-3:** read `Task.java`, then `TaskManager.java`, and explain each method in your own words.
- **Hour 4:** read `Main.java` and follow one action (adding a task) through all three files.
- **Afternoon:** make the changes below.

## Practice changes

1. Add a "Show only unfinished tasks" option.
2. Add a due date field to `Task`.
3. Add an "Edit title" option.
4. Sort tasks so unfinished ones come first.

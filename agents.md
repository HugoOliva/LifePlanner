# agents.md

Instructions for AI coding assistants (Claude, Copilot, etc.) working on this repository.

## Project

LifePlanner is a **console** dashboard in Java for personal data: workouts, sleep, meals and study hours. It is a university course project. The main user interface is a numbered text menu. `ui/index.html` is an optional, standalone page that reads and writes the same CSV; it must not replace the console menu.

## Hard rules (course constraints)

These are mandatory. Do not break them, even if another solution would be "better":

- Structured programming: `record`s or simple classes with `static` methods.
- **No inheritance** (`extends`), **no interfaces**, **no abstract classes**.
- **No Java Collections**: no `ArrayList`, `List`, `HashMap`, `Set`, etc. Use plain arrays with a counter (see `workouts` / `workoutCount` in `Main.java`).
- **No streams, lambdas or other high-level APIs.**
- Allowed: `Scanner`, `String` methods, `Integer.parseInt`, `Double.parseDouble`, `FileWriter`/`PrintWriter`, `try/catch`.

## Structure

```
src/main/java/
  Main.java        menus, workout array and counter, add/list workouts
  Input.java       console input helpers
  Workout.java     record for one workout entry
  WorkoutCsv.java  CSV export
ui/
  index.html     optional workouts page (plain HTML, CSS and JavaScript)
```

New data areas (sleep, meals, study) should follow the same pattern: one `record` per entry type plus an array and a counter in `Main`.

## Build and run

```bash
javac -d out src/main/java/*.java
java -cp out Main
```

There is no Maven/Gradle and no test framework. Always check that the code compiles with the command above before finishing.

## Domain rules

- **Total reps = sets × reps per set**, the same formula as the user's Google Sheet.
- The CSV columns and the total reps formula exist in both the Java code and `ui/index.html`. Change them in both places.
- Sync with Google Sheets is **option B**: the app writes `workouts.csv` with the same columns as the Sheet, and the user imports it manually. Keep the column order: `Date, Exercise, Sets, Reps per set, Total reps, Weight (kg)`. Automatic sync is pending.

## Documentation

When you add or change a feature, update:

- [features.md](features.md): numbered list, mark the status.
- [manual.md](manual.md): how to use it.
- [README.md](README.md): only if the overview changes.

Code and docs are written in English.

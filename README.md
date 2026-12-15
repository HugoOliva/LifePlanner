# LifePlanner

A console dashboard in Java for tracking your personal life data: **workouts, sleep, meals and study hours**.

LifePlanner runs in the terminal with a numbered menu. It is a structured-programming project: no frameworks, just plain Java. An optional HTML page lets you view and add workouts in the browser.

**Author:** Hugo Oliva

---

## Features

The full, numbered list of features and their status is in [features.md](features.md).

Planned areas:

| Area     | What you can log                                  |
|----------|---------------------------------------------------|
| Workouts | Exercises, sets and reps per set (synced with Google Sheets) |
| Sleep    | Hours slept per night                             |
| Meals    | What you ate and when                             |
| Study    | Hours studied per day/subject                     |

### Google Sheets integration

The minimum requirement is that the app works with my existing workouts Google Sheet.

- **Current approach (option B):** LifePlanner exports a CSV file with **the same columns as the Sheet**. You then import that CSV into Google Sheets by hand (`File → Import`).
- **Total reps** is calculated the same way as in the Sheet: `total reps = number of sets × reps per set`.
- **Pending:** automatic sync with the Google Sheets API.

---

## Getting started

### Requirements

- Java 17 or newer (needed for `record` and `switch` with `->`)

### Build and run

```bash
javac -d out src/main/java/*.java
java -cp out Main
```

### Usage

When the program starts, a numbered menu appears. Type the number of an option and press Enter:

```
=== LifePlanner ===
1. Workouts
2. Sleep
3. Meals
4. Study
5. Export workouts to CSV
0. Exit
>
```

### HTML page (optional)

Open [ui/index.html](ui/index.html) in a browser to open the exported `workouts.csv`, see the totals, add workouts and download the updated file.

For a step-by-step guide, see [manual.md](manual.md).

---

## Design constraints

This project is built for a programming course, so it follows these rules on purpose:

- **Structured programming only:** `record`s or simple classes with static methods.
- **No** inheritance, interfaces or abstract classes.
- **No** Java Collections (`ArrayList`, `HashMap`, …): data is stored in plain arrays.
- **No** streams, lambdas or other high-level APIs.

---

## Project documentation

| File                       | Contents                                          |
|----------------------------|---------------------------------------------------|
| [README.md](README.md)     | This overview                                     |
| [features.md](features.md) | Numbered list of features and their status        |
| [manual.md](manual.md)     | User manual                                       |
| [agents.md](agents.md)     | Notes and instructions for AI coding assistants   |

---

## Roadmap

- [ ] Basic console menu that compiles and runs
- [ ] Log workouts and calculate total reps
- [ ] Export workouts to CSV with the Sheet's columns
- [ ] Log sleep, meals and study hours
- [ ] Automatic Google Sheets sync

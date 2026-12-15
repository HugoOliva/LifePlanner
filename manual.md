# LifePlanner – User Manual

## 1. Starting the program

From the project folder:

```bash
javac -d out src/main/java/*.java
java -cp out Main
```

The main menu appears:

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

Type the number of an option and press **Enter**. If you type something that is not a valid number, the program asks again.

## 2. Workouts

Choose **1. Workouts** to open the workouts submenu.

### 2.1 Add a workout

Choose **1. Add workout** and answer each question:

| Question     | Example      | Notes                                  |
|--------------|--------------|----------------------------------------|
| Date         | `2026-12-15` | Format `YYYY-MM-DD`                    |
| Exercise     | `Squat`      | Any text                               |
| Sets         | `4`          | Whole number greater than 0            |
| Reps per set | `10`         | Whole number greater than 0            |
| Weight (kg)  | `60` or `42.5` | `0` for bodyweight exercises; `.` or `,` as decimal mark |

The program then shows the **total reps** (`sets × reps per set`). In the example above that is 40.

### 2.2 List workouts

Choose **2. List workouts** to see a table with all the workouts entered in this session.

Choose **0. Back** to return to the main menu.

## 3. Exporting to Google Sheets

1. In the main menu choose **5. Export workouts to CSV**.
2. The program creates `workouts.csv` in the folder you ran it from, with the columns:
   `Date, Exercise, Sets, Reps per set, Total reps, Weight (kg)`
3. Open your workouts Google Sheet and go to **File → Import → Upload**, pick `workouts.csv`, and choose **Append to current sheet**.

> ⚠️ Workouts are kept in memory only. **Export before you exit**, or the data from that session is lost. Each export overwrites the previous `workouts.csv`.

## 4. Sleep, Meals and Study

Not available yet. Choosing these options shows "Coming soon."

## 5. HTML page (optional)

Open `ui/index.html` in your browser (double-click the file). No installation or server is needed.

1. Export your workouts from the console app (section 3).
2. Click **Open CSV** and choose `workouts.csv`. The page shows the workouts and the total reps.
3. Fill in the form and click **Add workout** to add more.
4. Click **Download CSV** to save the updated `workouts.csv`, which you can import into Google Sheets.

> ⚠️ The page does not save anything by itself: download the CSV before closing it. The console app cannot load a CSV yet, so workouts added in the browser do not appear in the console.

## 6. Exiting

Choose **0. Exit** in the main menu.

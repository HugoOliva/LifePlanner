import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Scanner;

/**
 * LifePlanner - console dashboard for workouts, sleep, meals and study hours.
 *
 * Course rules: structured programming only. Records or simple classes,
 * no inheritance, no abstractions, no collections (plain arrays only).
 */
public class Main {

    static final int MAX_WORKOUTS = 500;
    static final String CSV_FILE = "workouts.csv";
    static final String CSV_HEADER = "Date,Exercise,Sets,Reps per set,Total reps,Weight (kg)";

    static Workout[] workouts = new Workout[MAX_WORKOUTS];
    static int workoutCount = 0;

    static Scanner in = new Scanner(System.in);

    public static void main(String[] args) {
        int option = -1;
        while (option != 0) {
            printMainMenu();
            option = readInt("> ");
            switch (option) {
                case 1 -> workoutsMenu();
                case 2, 3, 4 -> System.out.println("Coming soon.");
                case 5 -> exportWorkoutsToCsv();
                case 0 -> System.out.println("Bye!");
                default -> System.out.println("Invalid option.");
            }
        }
    }

    // ---------- Menus ----------

    static void printMainMenu() {
        System.out.println();
        System.out.println("=== LifePlanner ===");
        System.out.println("1. Workouts");
        System.out.println("2. Sleep");
        System.out.println("3. Meals");
        System.out.println("4. Study");
        System.out.println("5. Export workouts to CSV");
        System.out.println("0. Exit");
    }

    static void workoutsMenu() {
        int option = -1;
        while (option != 0) {
            System.out.println();
            System.out.println("--- Workouts ---");
            System.out.println("1. Add workout");
            System.out.println("2. List workouts");
            System.out.println("0. Back");
            option = readInt("> ");
            switch (option) {
                case 1 -> addWorkout();
                case 2 -> listWorkouts();
                case 0 -> { }
                default -> System.out.println("Invalid option.");
            }
        }
    }

    // ---------- Workouts ----------

    static void addWorkout() {
        if (workoutCount >= MAX_WORKOUTS) {
            System.out.println("Storage full (" + MAX_WORKOUTS + " workouts).");
            return;
        }
        String date = readText("Date (YYYY-MM-DD): ");
        String exercise = readText("Exercise: ");
        int sets = readPositiveInt("Sets: ");
        int reps = readPositiveInt("Reps per set: ");
        double weight = readDouble("Weight (kg, 0 if bodyweight): ");

        Workout w = new Workout(date, exercise, sets, reps, weight);
        workouts[workoutCount] = w;
        workoutCount++;
        System.out.println("Saved. Total reps: " + w.totalReps());
    }

    static void listWorkouts() {
        if (workoutCount == 0) {
            System.out.println("No workouts yet.");
            return;
        }
        System.out.printf("%-3s %-12s %-20s %5s %5s %6s %8s%n",
                "#", "Date", "Exercise", "Sets", "Reps", "Total", "Kg");
        for (int i = 0; i < workoutCount; i++) {
            Workout w = workouts[i];
            System.out.printf("%-3d %-12s %-20s %5d %5d %6d %8.1f%n",
                    i + 1, w.date(), w.exercise(), w.sets(), w.repsPerSet(), w.totalReps(), w.weightKg());
        }
    }

    static void exportWorkoutsToCsv() {
        try (PrintWriter out = new PrintWriter(new FileWriter(CSV_FILE))) {
            out.println(CSV_HEADER);
            for (int i = 0; i < workoutCount; i++) {
                Workout w = workouts[i];
                out.println(csvField(w.date()) + "," + csvField(w.exercise()) + ","
                        + w.sets() + "," + w.repsPerSet() + "," + w.totalReps() + "," + w.weightKg());
            }
            System.out.println("Exported " + workoutCount + " workouts to " + CSV_FILE);
            System.out.println("Import it in Google Sheets with File > Import.");
        } catch (IOException e) {
            System.out.println("Could not write " + CSV_FILE + ": " + e.getMessage());
        }
    }

    /** Quotes a text field if it contains a comma or a quote, as CSV requires. */
    static String csvField(String text) {
        if (text.indexOf(',') >= 0 || text.indexOf('"') >= 0) {
            return "\"" + text.replace("\"", "\"\"") + "\"";
        }
        return text;
    }

    // ---------- Input helpers ----------

    static String readText(String prompt) {
        String line = "";
        while (line.isEmpty()) {
            System.out.print(prompt);
            if (!in.hasNextLine()) {
                System.exit(0);
            }
            line = in.nextLine().trim();
        }
        return line;
    }

    static int readInt(String prompt) {
        while (true) {
            String line = readText(prompt);
            try {
                return Integer.parseInt(line);
            } catch (NumberFormatException e) {
                System.out.println("Please enter a whole number.");
            }
        }
    }

    static int readPositiveInt(String prompt) {
        int n = readInt(prompt);
        while (n <= 0) {
            System.out.println("Must be greater than 0.");
            n = readInt(prompt);
        }
        return n;
    }

    static double readDouble(String prompt) {
        while (true) {
            String line = readText(prompt).replace(',', '.');
            try {
                double d = Double.parseDouble(line);
                if (d >= 0) {
                    return d;
                }
                System.out.println("Cannot be negative.");
            } catch (NumberFormatException e) {
                System.out.println("Please enter a number, e.g. 42.5");
            }
        }
    }
}

/**
 * LifePlanner - console dashboard for workouts, sleep, meals and study hours.
 *
 * Course rules: structured programming only. Records or simple classes,
 * no inheritance, no abstractions, no collections (plain arrays only).
 */
public class Main {

    static final int MAX_WORKOUTS = 500;

    static Workout[] workouts = new Workout[MAX_WORKOUTS];
    static int workoutCount = 0;

    public static void main(String[] args) {
        int option = -1;
        while (option != 0) {
            printMainMenu();
            option = Input.readInt("> ");
            switch (option) {
                case 1 -> workoutsMenu();
                case 2, 3, 4 -> System.out.println("Coming soon.");
                case 5 -> WorkoutCsv.export(workouts, workoutCount);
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
            option = Input.readInt("> ");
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
        String date = Input.readText("Date (YYYY-MM-DD): ");
        String exercise = Input.readText("Exercise: ");
        int sets = Input.readPositiveInt("Sets: ");
        int reps = Input.readPositiveInt("Reps per set: ");
        double weight = Input.readDouble("Weight (kg, 0 if bodyweight): ");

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
}

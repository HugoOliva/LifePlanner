import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;

/** Writes workouts to a CSV file with the same columns as the workouts Google Sheet. */
public class WorkoutCsv {

    static final String CSV_FILE = "workouts.csv";
    static final String CSV_HEADER = "Date,Exercise,Sets,Reps per set,Total reps,Weight (kg)";

    static void export(Workout[] workouts, int workoutCount) {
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
}

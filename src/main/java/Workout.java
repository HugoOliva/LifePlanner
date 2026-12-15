/**
 * One workout entry: one exercise done on one day.
 * Same columns as the workouts Google Sheet.
 */
public record Workout(String date, String exercise, int sets, int repsPerSet, double weightKg) {

    /** Total reps = number of sets x reps per set (same formula as the Sheet). */
    public int totalReps() {
        return sets * repsPerSet;
    }
}

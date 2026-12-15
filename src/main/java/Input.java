import java.util.Scanner;

/** Console input helpers: each one asks again until the answer is valid. */
public class Input {

    static Scanner in = new Scanner(System.in);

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

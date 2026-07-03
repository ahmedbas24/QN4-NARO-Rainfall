import java.util.Random;

public class NAROFRainfall {
    public static void main(String[] args) {
        System.out.println("===== QN4: NARO Rainfall Analysis =====\n");

        Random rand = new Random();
        double[] rainfall = new double[30];
        double total = 0;
        int wetDays = 0;

        // (i) Generate 30 random daily rainfall readings between 0 and 60 mm
        System.out.println("--- Daily Rainfall Readings ---");
        for (int i = 0; i < 30; i++) {
            rainfall[i] = rand.nextDouble() * 60;
            System.out.printf("Day %2d: %.2f mm%n", (i + 1), rainfall[i]);
        }

        // (ii) Compute total and average
        for (int i = 0; i < 30; i++) {
            total += rainfall[i];
        }
        double average = total / 30;
        System.out.printf("%nTotal Monthly Rainfall: %.2f mm%n", total);
        System.out.printf("Average Daily Rainfall: %.2f mm%n", average);

        // (iii) Count wet days (rainfall > 30 mm)
        for (int i = 0; i < 30; i++) {
            if (rainfall[i] > 30) {
                wetDays++;
            }
        }
        System.out.println("Number of Wet Days (>30 mm): " + wetDays);

        // (iv) Classify the month using if-else-if
        if (total <= 300) {
            System.out.println("Month Classification: Dry");
        } else if (total >= 600) {
            System.out.println("Month Classification: Flood-risk");
        } else {
            System.out.println("Month Classification: Normal");
        }

        // ===== Bonus: Q4(c) code output verification =====
        System.out.println("\n--- Q4(c) Code Trace ---");
        int[] r = {12, 5, 20, 8, 15};
        int t = 0;
        for (int i = 0; i < r.length; i++) {
            if (r[i] > 10) t += r[i];
        }
        System.out.println(t); // Output: 47
    }
}

import java.util.Random;

public class NARORainfallMonitor {
    public static void main(String[] args) {
        Random random = new Random();
        int[] dailyRainfall = new int[30];
        int total = 0;
        int wetDays = 0;
        
        System.out.println("=== NARO Rainfall Monitor - Namulonge ===");
        System.out.println("Daily Rainfall Readings (mm):");
        
        // (i) Generate 30 random daily readings (0-60mm)
        for (int day = 0; day < 30; day++) {
            dailyRainfall[day] = random.nextInt(61); // 0-60 inclusive
            total += dailyRainfall[day];
            
            System.out.printf("Day %2d: %3d mm", (day + 1), dailyRainfall[day]);
            
            // (iv) Part of classification - display daily status
            if (dailyRainfall[day] > 30) {
                System.out.println(" (Wet)");
                wetDays++;
            } else if (dailyRainfall[day] > 15) {
                System.out.println(" (Moderate)");
            } else {
                System.out.println(" (Dry)");
            }
        }
        
        // (ii) Calculate and display total and average
        double average = total / 30.0;
        System.out.println("\n=== Summary ===");
        System.out.println("Total Rainfall: " + total + " mm");
        System.out.printf("Average Rainfall: %.2f mm\n", average);
        
        // (iii) Count and report wet days
        System.out.println("Wet Days (>30mm): " + wetDays + " days");
        
        // (iv) Classify the month
        System.out.print("Month Classification: ");
        if (total <= 300) {
            System.out.println("DRY - Total ≤ 300mm");
        } else if (total >= 600) {
            System.out.println("FLOOD-RISK - Total ≥ 600mm");
        } else {
            System.out.println("NORMAL - 300-600mm");
        }
    }
}
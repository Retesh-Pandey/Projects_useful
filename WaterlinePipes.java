import java.util.Scanner;

public class WaterlinePipes {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("=== Waterline Pipe Monitoring System ===");

        System.out.print("Enter Pipe ID: ");
        String pipeId = sc.nextLine();

        System.out.print("Enter Pipe Length (meters): ");
        double length = sc.nextDouble();

        System.out.print("Enter Water Flow Rate (liters/minute): ");
        double flowRate = sc.nextDouble();

        System.out.print("Enter Pressure (bar): ");
        double pressure = sc.nextDouble();

        System.out.println("\n--- Pipe Report ---");
        System.out.println("Pipe ID: " + pipeId);
        System.out.println("Length: " + length + " meters");
        System.out.println("Flow Rate: " + flowRate + " liters/minute");
        System.out.println("Pressure: " + pressure + " bar");

        if (pressure < 2) {
            System.out.println("Status: Possible Leakage Detected!");
        } else if (pressure > 8) {
            System.out.println("Status: High Pressure Warning!");
        } else {
            System.out.println("Status: Pipe Operating Normally");
        }

        double dailyWater = flowRate * 60 * 24;

        System.out.println("Estimated Daily Water Supply: "
                + dailyWater + " liters");

        sc.close();
    }
}
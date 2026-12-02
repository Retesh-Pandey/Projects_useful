import java.util.Scanner;

public class WifiIssueAnalyzer {

    public static void analyzeIssue(int signalStrength, boolean internetAvailable,
                                    int connectedDevices, boolean routerRestarted) {

        System.out.println("\n----- WiFi Diagnosis Report -----");

        if (signalStrength < 30) {
            System.out.println("Problem: Weak WiFi Signal");
            System.out.println("Solution: Move closer to the router or use a WiFi extender.");
        }

        if (!internetAvailable) {
            System.out.println("Problem: No Internet Connection");
            System.out.println("Solution: Check ISP status or reconnect modem.");
        }

        if (connectedDevices > 10) {
            System.out.println("Problem: Too Many Connected Devices");
            System.out.println("Solution: Disconnect unused devices.");
        }

        if (!routerRestarted) {
            System.out.println("Problem: Router has not been restarted recently.");
            System.out.println("Solution: Restart the router.");
        }

        if (signalStrength >= 30 && internetAvailable &&
            connectedDevices <= 10 && routerRestarted) {
            System.out.println("WiFi appears to be functioning normally.");
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("=== WiFi Issue Analyzer ===");

        System.out.print("Enter Signal Strength (0-100): ");
        int signalStrength = sc.nextInt();

        System.out.print("Is Internet Available? (true/false): ");
        boolean internetAvailable = sc.nextBoolean();

        System.out.print("Number of Connected Devices: ");
        int connectedDevices = sc.nextInt();

        System.out.print("Has Router Been Restarted Recently? (true/false): ");
        boolean routerRestarted = sc.nextBoolean();

        analyzeIssue(signalStrength, internetAvailable,
                     connectedDevices, routerRestarted);

        sc.close();
    }
}
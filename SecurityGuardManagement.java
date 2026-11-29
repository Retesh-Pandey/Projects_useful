import java.util.Scanner;

class SecurityGuard {
    int guardId;
    String name;
    String shift;
    boolean onDuty;

    SecurityGuard(int guardId, String name, String shift, boolean onDuty) {
        this.guardId = guardId;
        this.name = name;
        this.shift = shift;
        this.onDuty = onDuty;
    }

    void displayDetails() {
        System.out.println("\nGuard ID: " + guardId);
        System.out.println("Name: " + name);
        System.out.println("Shift: " + shift);
        System.out.println("On Duty: " + (onDuty ? "Yes" : "No"));
    }
}

public class SecurityGuardManagement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Guard ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Guard Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Shift (Day/Night): ");
        String shift = sc.nextLine();

        System.out.print("Is Guard On Duty? (true/false): ");
        boolean onDuty = sc.nextBoolean();

        SecurityGuard guard = new SecurityGuard(id, name, shift, onDuty);

        System.out.println("\n--- Security Guard Details ---");
        guard.displayDetails();

        sc.close();
    }
}
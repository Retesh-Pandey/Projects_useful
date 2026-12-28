import java.util.Scanner;

public class Cleaning {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("=== CLEANING SERVICE SYSTEM ===");

        System.out.println("1. House Cleaning - Rs. 500");
        System.out.println("2. Office Cleaning - Rs. 1000");
        System.out.println("3. Car Cleaning - Rs. 300");
        System.out.println("4. Bathroom Cleaning - Rs. 200");
        System.out.println("5. Deep Cleaning - Rs. 1500");

        System.out.print("Enter your choice: ");
        int choice = sc.nextInt();

        System.out.print("Enter number of units: ");
        int units = sc.nextInt();

        int price = 0;
        String service = "";

        switch (choice) {
            case 1:
                service = "House Cleaning";
                price = 500;
                break;
            case 2:
                service = "Office Cleaning";
                price = 1000;
                break;
            case 3:
                service = "Car Cleaning";
                price = 300;
                break;
            case 4:
                service = "Bathroom Cleaning";
                price = 200;
                break;
            case 5:
                service = "Deep Cleaning";
                price = 1500;
                break;
            default:
                System.out.println("Invalid choice!");
                sc.close();
                return;
        }

        if (units <= 0) {
            System.out.println("Invalid number of units!");
            sc.close();
            return;
        }

        int total = price * units;

        System.out.println("\n=== CLEANING BILL ===");
        System.out.println("Service: " + service);
        System.out.println("Units: " + units);
        System.out.println("Price per Unit: Rs. " + price);
        System.out.println("Total Amount: Rs. " + total);
        System.out.println("Cleaning Service Booked Successfully!");

        sc.close();
    }
}
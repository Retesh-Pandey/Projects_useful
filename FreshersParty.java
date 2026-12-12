import java.util.Scanner;

public class FreshersParty {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int totalStudents = 0;
        int choice;

        do {
            System.out.println("\n===== FRESHERS PARTY MANAGEMENT =====");
            System.out.println("1. Register Student");
            System.out.println("2. View Total Registrations");
            System.out.println("3. Calculate Collection");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    sc.nextLine();
                    System.out.print("Enter Student Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Branch: ");
                    String branch = sc.nextLine();

                    System.out.println("\nRegistration Successful!");
                    System.out.println("Name   : " + name);
                    System.out.println("Branch : " + branch);

                    totalStudents++;
                    break;

                case 2:
                    System.out.println("Total Registered Students: " + totalStudents);
                    break;

                case 3:
                    System.out.print("Enter Fee per Student: ");
                    double fee = sc.nextDouble();

                    double collection = totalStudents * fee;

                    System.out.println("Total Collection: Rs. " + collection);
                    break;

                case 4:
                    System.out.println("Thank you! Freshers Party System Closed.");
                    break;

                default:
                    System.out.println("Invalid Choice!");
            }

        } while (choice != 4);

        sc.close();
    }
}
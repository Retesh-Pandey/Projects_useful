import java.util.Scanner;

public class Internship {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("===== INTERNSHIP PORTAL =====");

        System.out.print("Enter your name: ");
        String name = sc.nextLine();

        System.out.print("Enter your college: ");
        String college = sc.nextLine();

        System.out.print("Enter your year of study: ");
        int year = sc.nextInt();

        System.out.println("\nAvailable Internships:");
        System.out.println("1. Java Developer");
        System.out.println("2. Web Developer");
        System.out.println("3. Data Analyst");
        System.out.println("4. AI/ML Intern");
        System.out.println("5. Cybersecurity Intern");

        System.out.print("\nChoose internship (1-5): ");
        int choice = sc.nextInt();

        String internship = "";

        switch (choice) {
            case 1:
                internship = "Java Developer";
                break;
            case 2:
                internship = "Web Developer";
                break;
            case 3:
                internship = "Data Analyst";
                break;
            case 4:
                internship = "AI/ML Intern";
                break;
            case 5:
                internship = "Cybersecurity Intern";
                break;
            default:
                System.out.println("Invalid choice!");
                sc.close();
                return;
        }

        System.out.print("Enter your CGPA: ");
        double cgpa = sc.nextDouble();

        System.out.println("\n===== APPLICATION RESULT =====");

        if (year >= 2 && year <= 4 && cgpa >= 7.0 && cgpa <= 10.0) {
            System.out.println("Application Submitted Successfully!");
            System.out.println("Student Name: " + name);
            System.out.println("College: " + college);
            System.out.println("Internship: " + internship);
            System.out.println("Status: Eligible");
        } else {
            System.out.println("You are not eligible for this internship.");
        }

        sc.close();
    }
}
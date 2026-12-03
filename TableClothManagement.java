import java.util.Scanner;

class TableCloth {
    String clothId;
    String color;
    boolean clean;
    double length;
    double width;

    TableCloth(String clothId, String color, boolean clean,
               double length, double width) {
        this.clothId = clothId;
        this.color = color;
        this.clean = clean;
        this.length = length;
        this.width = width;
    }

    double calculateArea() {
        return length * width;
    }

    void displayDetails() {
        System.out.println("\n--- Table Cloth Details ---");
        System.out.println("ID: " + clothId);
        System.out.println("Color: " + color);
        System.out.println("Clean: " + (clean ? "Yes" : "No"));
        System.out.println("Length: " + length + " meters");
        System.out.println("Width: " + width + " meters");
        System.out.println("Area: " + calculateArea() + " sq. meters");
    }
}

public class TableClothManagement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Table Cloth ID: ");
        String id = sc.nextLine();

        System.out.print("Enter Color: ");
        String color = sc.nextLine();

        System.out.print("Is the cloth clean? (true/false): ");
        boolean clean = sc.nextBoolean();

        System.out.print("Enter Length (meters): ");
        double length = sc.nextDouble();

        System.out.print("Enter Width (meters): ");
        double width = sc.nextDouble();

        TableCloth cloth = new TableCloth(id, color, clean, length, width);

        cloth.displayDetails();

        if (cloth.clean) {
            System.out.println("Status: Ready for use.");
        } else {
            System.out.println("Status: Needs washing.");
        }

        sc.close();
    }
}
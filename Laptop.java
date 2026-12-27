import java.util.Scanner;

public class Laptop {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String[] brands = {"HP", "Dell", "Lenovo", "Asus", "Apple MacBook"};
        int[] prices = {45000, 55000, 40000, 60000, 95000};
        int[] ram = {8, 16, 8, 16, 16};
        int[] storage = {512, 512, 256, 512, 512};

        int choice;

        do {
            System.out.println("\n===== LAPTOP SHOWROOM =====");
            System.out.println("1. View All Laptops");
            System.out.println("2. Search Laptop");
            System.out.println("3. Buy Laptop");
            System.out.println("4. Compare Laptops");
            System.out.println("5. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    for (int i = 0; i < brands.length; i++) {
                        System.out.println("\nLaptop " + (i + 1));
                        System.out.println("Brand: " + brands[i]);
                        System.out.println("Price: Rs." + prices[i]);
                        System.out.println("RAM: " + ram[i] + " GB");
                        System.out.println("Storage: " + storage[i] + " GB");
                    }
                    break;

                case 2:
                    System.out.print("Enter laptop brand: ");
                    String search = sc.next();

                    boolean found = false;

                    for (int i = 0; i < brands.length; i++) {
                        if (brands[i].equalsIgnoreCase(search)) {
                            System.out.println("Laptop: " + brands[i]);
                            System.out.println("Price: Rs." + prices[i]);
                            System.out.println("RAM: " + ram[i] + " GB");
                            System.out.println("Storage: " + storage[i] + " GB");
                            found = true;
                        }
                    }

                    if (!found) {
                        System.out.println("Laptop not found!");
                    }
                    break;

                case 3:
                    System.out.print("Enter laptop number (1-5): ");
                    int buy = sc.nextInt();

                    if (buy >= 1 && buy <= 5) {
                        System.out.println("Laptop: " + brands[buy - 1]);
                        System.out.println("Total Price: Rs." + prices[buy - 1]);
                        System.out.println("Purchase Successful!");
                    } else {
                        System.out.println("Invalid laptop number!");
                    }
                    break;

                case 4:
                    System.out.print("Enter first laptop number: ");
                    int a = sc.nextInt();

                    System.out.print("Enter second laptop number: ");
                    int b = sc.nextInt();

                    if (a >= 1 && a <= 5 && b >= 1 && b <= 5) {
                        System.out.println("\n" + brands[a - 1] +
                                " vs " + brands[b - 1]);

                        System.out.println("Prices: Rs." + prices[a - 1]
                                + " vs Rs." + prices[b - 1]);

                        System.out.println("RAM: " + ram[a - 1]
                                + " GB vs " + ram[b - 1] + " GB");

                        System.out.println("Storage: " + storage[a - 1]
                                + " GB vs " + storage[b - 1] + " GB");

                        if (prices[a - 1] < prices[b - 1]) {
                            System.out.println(brands[a - 1] + " is cheaper.");
                        } else if (prices[b - 1] < prices[a - 1]) {
                            System.out.println(brands[b - 1] + " is cheaper.");
                        } else {
                            System.out.println("Both have the same price.");
                        }
                    } else {
                        System.out.println("Invalid laptop number!");
                    }
                    break;

                case 5:
                    System.out.println("Thank you for visiting!");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 5);

        sc.close();
    }
}
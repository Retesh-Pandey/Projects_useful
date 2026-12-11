import java.util.Scanner;

public class StickerPosterManager {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("=== Sticker & Poster Design Manager ===");

        System.out.print("Enter Customer Name: ");
        String customer = sc.nextLine();

        System.out.println("\nChoose Product:");
        System.out.println("1. Sticker");
        System.out.println("2. Poster");
        System.out.print("Enter choice: ");
        int choice = sc.nextInt();

        System.out.print("Enter Quantity: ");
        int quantity = sc.nextInt();

        double pricePerUnit = 0;
        String product = "";

        if (choice == 1) {
            product = "Sticker";

            System.out.println("\nSticker Types:");
            System.out.println("1. Vinyl Sticker (₹10 each)");
            System.out.println("2. Holographic Sticker (₹15 each)");
            System.out.print("Select type: ");
            int type = sc.nextInt();

            if (type == 1) {
                pricePerUnit = 10;
            } else if (type == 2) {
                pricePerUnit = 15;
            } else {
                System.out.println("Invalid Type!");
                return;
            }

        } else if (choice == 2) {
            product = "Poster";

            System.out.println("\nPoster Sizes:");
            System.out.println("1. A4 Poster (₹50 each)");
            System.out.println("2. A3 Poster (₹100 each)");
            System.out.print("Select size: ");
            int size = sc.nextInt();

            if (size == 1) {
                pricePerUnit = 50;
            } else if (size == 2) {
                pricePerUnit = 100;
            } else {
                System.out.println("Invalid Size!");
                return;
            }

        } else {
            System.out.println("Invalid Choice!");
            return;
        }

        double total = pricePerUnit * quantity;

        if (total >= 1000) {
            total = total - (total * 0.10); // 10% discount
        }

        System.out.println("\n========= BILL =========");
        System.out.println("Customer : " + customer);
        System.out.println("Product  : " + product);
        System.out.println("Quantity : " + quantity);
        System.out.println("Total Amount : ₹" + total);
        System.out.println("========================");

        sc.close();
    }
}
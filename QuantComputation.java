import java.util.Scanner;

public class QuantComputation {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("=== Quant Computation System ===");
        System.out.println("1. Percentage");
        System.out.println("2. Profit or Loss");
        System.out.println("3. Simple Interest");
        System.out.println("4. Compound Interest");
        System.out.println("5. Average");
        System.out.print("Choose an option: ");

        int choice = sc.nextInt();

        switch (choice) {
            case 1:
                System.out.print("Enter obtained marks: ");
                double obtained = sc.nextDouble();

                System.out.print("Enter total marks: ");
                double total = sc.nextDouble();

                double percentage = (obtained / total) * 100;
                System.out.println("Percentage = " + percentage + "%");
                break;

            case 2:
                System.out.print("Enter Cost Price: ");
                double cp = sc.nextDouble();

                System.out.print("Enter Selling Price: ");
                double sp = sc.nextDouble();

                if (sp > cp)
                    System.out.println("Profit = " + (sp - cp));
                else if (cp > sp)
                    System.out.println("Loss = " + (cp - sp));
                else
                    System.out.println("No Profit No Loss");
                break;

            case 3:
                System.out.print("Enter Principal: ");
                double p = sc.nextDouble();

                System.out.print("Enter Rate (%): ");
                double r = sc.nextDouble();

                System.out.print("Enter Time (years): ");
                double t = sc.nextDouble();

                double si = (p * r * t) / 100;
                System.out.println("Simple Interest = " + si);
                break;

            case 4:
                System.out.print("Enter Principal: ");
                p = sc.nextDouble();

                System.out.print("Enter Rate (%): ");
                r = sc.nextDouble();

                System.out.print("Enter Time (years): ");
                t = sc.nextDouble();

                double amount = p * Math.pow((1 + r / 100), t);
                double ci = amount - p;

                System.out.println("Compound Interest = " + ci);
                break;

            case 5:
                System.out.print("Enter number of values: ");
                int n = sc.nextInt();

                double sum = 0;

                for (int i = 1; i <= n; i++) {
                    System.out.print("Enter value " + i + ": ");
                    sum += sc.nextDouble();
                }

                System.out.println("Average = " + (sum / n));
                break;

            default:
                System.out.println("Invalid Choice");
        }

        sc.close();
    }
}
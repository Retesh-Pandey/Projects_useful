import java.util.Scanner;

class Recharge {
    String mobileNumber;
    String operator;
    double amount;

    Recharge(String mobileNumber, String operator, double amount) {
        this.mobileNumber = mobileNumber;
        this.operator = operator;
        this.amount = amount;
    }

    void displayRecharge() {
        System.out.println("\n----- Recharge Successful -----");
        System.out.println("Mobile Number: " + mobileNumber);
        System.out.println("Operator: " + operator);
        System.out.println("Recharge Amount: ₹" + amount);
        System.out.println("Status: Success");
    }
}

public class MobileRechargeSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("=== Mobile Recharge System ===");

        System.out.print("Enter Mobile Number: ");
        String mobileNumber = sc.nextLine();

        System.out.print("Enter Operator (Jio/Airtel/Vi/BSNL): ");
        String operator = sc.nextLine();

        System.out.print("Enter Recharge Amount: ");
        double amount = sc.nextDouble();

        Recharge recharge = new Recharge(mobileNumber, operator, amount);

        recharge.displayRecharge();

        sc.close();
    }
}
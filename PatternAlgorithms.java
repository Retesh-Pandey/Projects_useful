import java.util.Scanner;

public class PatternAlgorithms {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Pattern Menu");
        System.out.println("1. Square");
        System.out.println("2. Right Triangle");
        System.out.println("3. Inverted Triangle");
        System.out.println("4. Pyramid");
        System.out.println("5. Diamond");
        System.out.println("6. Floyd's Triangle");
        System.out.println("7. Pascal Triangle");

        System.out.print("Enter choice: ");
        int choice = sc.nextInt();

        System.out.print("Enter size: ");
        int n = sc.nextInt();

        switch (choice) {
            case 1:
                square(n);
                break;
            case 2:
                rightTriangle(n);
                break;
            case 3:
                invertedTriangle(n);
                break;
            case 4:
                pyramid(n);
                break;
            case 5:
                diamond(n);
                break;
            case 6:
                floydTriangle(n);
                break;
            case 7:
                pascalTriangle(n);
                break;
            default:
                System.out.println("Invalid Choice");
        }

        sc.close();
    }

    static void square(int n) {
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= n; j++) {
                System.out.print("* ");
            }
            System.out.println();
        }
    }

    static void rightTriangle(int n) {
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print("* ");
            }
            System.out.println();
        }
    }

    static void invertedTriangle(int n) {
        for (int i = n; i >= 1; i--) {
            for (int j = 1; j <= i; j++) {
                System.out.print("* ");
            }
            System.out.println();
        }
    }

    static void pyramid(int n) {
        for (int i = 1; i <= n; i++) {

            for (int j = i; j < n; j++) {
                System.out.print(" ");
            }

            for (int k = 1; k <= (2 * i - 1); k++) {
                System.out.print("*");
            }

            System.out.println();
        }
    }

    static void diamond(int n) {
        for (int i = 1; i <= n; i++) {
            for (int j = i; j < n; j++) {
                System.out.print(" ");
            }
            for (int k = 1; k <= (2 * i - 1); k++) {
                System.out.print("*");
            }
            System.out.println();
        }

        for (int i = n - 1; i >= 1; i--) {
            for (int j = n; j > i; j--) {
                System.out.print(" ");
            }
            for (int k = 1; k <= (2 * i - 1); k++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }

    static void floydTriangle(int n) {
        int num = 1;

        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print(num + " ");
                num++;
            }
            System.out.println();
        }
    }

    static void pascalTriangle(int n) {
        for (int i = 0; i < n; i++) {
            int num = 1;

            for (int j = 0; j < n - i; j++) {
                System.out.print(" ");
            }

            for (int j = 0; j <= i; j++) {
                System.out.print(num + " ");
                num = num * (i - j) / (j + 1);
            }

            System.out.println();
        }
    }
}
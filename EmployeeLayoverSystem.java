import java.util.ArrayList;
import java.util.Scanner;

class Employee {
    int id;
    String name;
    String department;
    int layoverDays;

    Employee(int id, String name, String department, int layoverDays) {
        this.id = id;
        this.name = name;
        this.department = department;
        this.layoverDays = layoverDays;
    }

    void display() {
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Department: " + department);
        System.out.println("Layover Days: " + layoverDays);
        System.out.println("--------------------------");
    }
}

public class EmployeeLayoverSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Employee> employees = new ArrayList<>();

        while (true) {
            System.out.println("\n===== Employee Layover Management =====");
            System.out.println("1. Add Employee");
            System.out.println("2. View Employees in Layover");
            System.out.println("3. Find Employee with Maximum Layover");
            System.out.println("4. Update Layover Days");
            System.out.println("5. Exit");
            System.out.print("Enter Choice: ");

            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter Employee ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Department: ");
                    String dept = sc.nextLine();

                    System.out.print("Enter Layover Days: ");
                    int days = sc.nextInt();

                    employees.add(new Employee(id, name, dept, days));
                    System.out.println("Employee Added Successfully!");
                    break;

                case 2:
                    if (employees.isEmpty()) {
                        System.out.println("No Employees Found.");
                    } else {
                        for (Employee e : employees) {
                            e.display();
                        }
                    }
                    break;

                case 3:
                    if (employees.isEmpty()) {
                        System.out.println("No Data Available.");
                    } else {
                        Employee max = employees.get(0);

                        for (Employee e : employees) {
                            if (e.layoverDays > max.layoverDays) {
                                max = e;
                            }
                        }

                        System.out.println("\nEmployee with Highest Layover:");
                        max.display();
                    }
                    break;

                case 4:
                    System.out.print("Enter Employee ID: ");
                    int searchId = sc.nextInt();
                    boolean found = false;

                    for (Employee e : employees) {
                        if (e.id == searchId) {
                            System.out.print("Enter New Layover Days: ");
                            e.layoverDays = sc.nextInt();
                            found = true;
                            System.out.println("Layover Updated Successfully!");
                            break;
                        }
                    }

                    if (!found) {
                        System.out.println("Employee Not Found.");
                    }
                    break;

                case 5:
                    System.out.println("Exiting System...");
                    sc.close();
                    System.exit(0);

                default:
                    System.out.println("Invalid Choice.");
            }
        }
    }
}
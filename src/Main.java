import java.util.Scanner;

// Main class to run the program
public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);         // For user input
        EmployeeManager manager = new EmployeeManager(); // Business logic object

        while (true) {   // Runs until user exits
            System.out.println("\n--- Employee Record Handler ---");
            System.out.println("1. Add Employee");
            System.out.println("2. View Employees");
            System.out.println("3. Delete Employee");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");

            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    // Input employee details
                    System.out.print("Enter ID(in digits): ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Salary: ");
                    double salary = sc.nextDouble();
                    sc.nextLine();

                    System.out.print("Enter Joining Date: ");
                    String date = sc.nextLine();

                    System.out.print("Enter Working Days: ");
                    int work = sc.nextInt();

                    System.out.print("Enter Absent Days: ");
                    int abs = sc.nextInt();

                    // Create employee object
                    Employee emp = new Employee(id, name, salary, date, work, abs);

                    // Add employee to manager
                    manager.addEmployee(emp);
                    break;

                case 2:
                    manager.viewEmployees();
                    break;

                case 3:
                    System.out.print("Enter Employee ID to delete: ");
                    int delId = sc.nextInt();
                    manager.deleteEmployee(delId);
                    break;

                case 4:
                    System.out.println("Exiting system...");
                    System.exit(0);

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}

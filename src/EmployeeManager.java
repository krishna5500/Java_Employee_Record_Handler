import java.util.*;

// This class contains all business logic
class EmployeeManager {

    // Stores employee objects dynamically
    private ArrayList<Employee> employees = new ArrayList<>();

    // Adds new employee to list
    public void addEmployee(Employee e) {
        employees.add(e);
        System.out.println("Employee added successfully!");
    }

    // Displays all employee records
    public void viewEmployees() {
        if (employees.isEmpty()) {
            System.out.println("No employee records found.");
            return;
        }

        System.out.println("ID\tName\tJoin Date\tWorkDays\tAbsent\tPayable Salary");
        for (Employee e : employees) {
            e.display(); // Polymorphic call
        }
    }

    // Deletes employee using ID
    public void deleteEmployee(int id) {
        Iterator<Employee> it = employees.iterator();
        boolean found = false;

        while (it.hasNext()) {
            if (it.next().getId() == id) {
                it.remove(); // Safe deletion
                found = true;
                System.out.println("Employee removed successfully.");
                break;
            }
        }

        if (!found)
            System.out.println("Employee not found.");
    }
}

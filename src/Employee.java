// Employee class inherits Person class
class Employee extends Person {

    // Encapsulation: private variables
    private double salary;
    private String joiningDate;
    private int workingDays;
    private int absentDays;

    // Constructor to initialize employee details
    public Employee(int id, String name, double salary, String joiningDate,
                    int workingDays, int absentDays) {
        super(id, name); // Calling parent constructor
        this.salary = salary;
        this.joiningDate = joiningDate;
        this.workingDays = workingDays;
        this.absentDays = absentDays;
    }

    // Getter to access employee ID
    public int getId() {
        return id;
    }

    // Method to calculate salary based on attendance
    public double calculatePayableSalary() {
        int presentDays = workingDays - absentDays;   // Calculate present days
        double perDaySalary = salary / workingDays;   // Salary per day
        return presentDays * perDaySalary;            // Final payable salary
    }

    // Polymorphism: Overriding display() method
    @Override
    public void display() {
        System.out.println(id + "\t" + name + "\t" + joiningDate + "\t"
                + workingDays + "\t" + absentDays + "\t" + calculatePayableSalary());
    }
}

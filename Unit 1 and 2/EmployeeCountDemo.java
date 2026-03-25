class Employee {
    String name;
    int id;

    // Static variable
    static int employeeCount = 0;

    // Constructor
    Employee(String name, int id) {
        this.name = name;
        this.id = id;
        employeeCount++; // increment count
    }

    // Static method to display count
    static void displayCount() {
        System.out.println("Total Employees: " + employeeCount);
    }
}

// Main class
public class EmployeeCountDemo {
    public static void main(String[] args) {

        Employee e1 = new Employee("Alice", 101);
        Employee e2 = new Employee("Bob", 102);
        Employee e3 = new Employee("Charlie", 103);

        // Display total employees
        Employee.displayCount();
    }
}
class Employee {
    String name;
    double salary;

    // Constructor using 'this' keyword
    Employee(String name, double salary) {
        this.name = name;
        this.salary = salary;
    }

    // Method to display details
    void display() {
        System.out.println("Name: " + name);
        System.out.println("Salary: ₹" + salary);
    }
}

// Main class
public class EmployeeThisDemo {
    public static void main(String[] args) {

        Employee e1 = new Employee("Alice", 50000);
        Employee e2 = new Employee("Bob", 60000);

        e1.display();
        System.out.println();
        e2.display();
    }
}
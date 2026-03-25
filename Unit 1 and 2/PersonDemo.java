// Base class
class Person {
    void role() {
        System.out.println("I am a person.");
    }
}

// Level 1: Employee
class Employee extends Person {
    void role() {
        System.out.println("I am an employee.");
    }
}

// Level 2: Manager
class Manager extends Employee {
    void role() {
        System.out.println("I am a manager.");
    }
}

// Main class
public class PersonDemo {
    public static void main(String[] args) {

        // Runtime polymorphism
        Person p;

        p = new Person();
        p.role();

        p = new Employee();
        p.role();

        p = new Manager();
        p.role();
    }
}
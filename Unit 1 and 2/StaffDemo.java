// Base class
class Staff {
    void work() {
        System.out.println("Staff members perform their duties.");
    }
}

// Doctor class
class Doctor extends Staff {
    void work() {
        System.out.println("Doctor treats patients.");
    }
}

// Nurse class
class Nurse extends Staff {
    void work() {
        System.out.println("Nurse takes care of patients.");
    }
}

// Receptionist class
class Receptionist extends Staff {
    void work() {
        System.out.println("Receptionist manages appointments.");
    }
}

// Main class
public class StaffDemo {
    public static void main(String[] args) {

        // Runtime polymorphism
        Staff s;

        s = new Doctor();
        s.work();

        s = new Nurse();
        s.work();

        s = new Receptionist();
        s.work();
    }
}
class Calculator {

    // Method 1: two integers
    int add(int a, int b) {
        return a + b;
    }

    // Method 2: three integers
    int add(int a, int b, int c) {
        return a + b + c;
    }

    // Method 3: two doubles
    double add(double a, double b) {
        return a + b;
    }

    public static void main(String[] args) {
        Calculator calc = new Calculator();

        System.out.println("Sum of 2 integers: " + calc.add(5, 10));
        System.out.println("Sum of 3 integers: " + calc.add(2, 4, 6));
        System.out.println("Sum of 2 doubles: " + calc.add(3.5, 2.5));
    }
}
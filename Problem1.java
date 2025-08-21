import java.util.Scanner;

class problem1 {
    double a, b;

    // Constructor to set values
    problem1(double a, double b) {
        this.a = a;
        this.b = b;
    }

    // Method to perform calculation
    public double operate(String type) {
        if (type.equalsIgnoreCase("add")) {
            return a + b;
        } else if (type.equalsIgnoreCase("sub")) {
            return a - b;
        } else if (type.equalsIgnoreCase("mul")) {
            return a * b;
        } else if (type.equalsIgnoreCase("div")) {
            if (b != 0) {
                return a / b;
            } else {
                System.out.println("Error: Cannot divide by zero");
                return 0;
            }
        } else {
            System.out.println("Invalid operation");
            return 0;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first number: ");
        double a = sc.nextDouble();

        System.out.print("Enter second number: ");
        double b = sc.nextDouble();

        System.out.print("Enter operation (add, sub, mul, div): ");
        String type = sc.next();

        problem1 calc = new problem1(a, b);
        double result = calc.operate(type);

        System.out.println("Result: " + result);
        sc.close();
    }
}

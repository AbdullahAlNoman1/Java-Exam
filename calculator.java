public class Calculator {

    int add(int a, int b) {
        return a + b;
    }

    int subtract(int a, int b) {
        return a - b;
    }

    int multiply(int a, int b) {
        return a * b;
    }

    int divide(int a, int b) {
        try {
            return a / b;
        } catch (ArithmeticException e) {
            System.out.println("Zero diye vag kora jai na");
            return 0;
        }
    }

    public static void main(String[] args) {

        Calculator c = new Calculator();

        System.out.println("Add = " + c.add(10, 5));
        System.out.println("Subtract = " + c.subtract(10, 5));
        System.out.println("Multiply = " + c.multiply(10, 5));
        System.out.println("Divide = " + c.divide(10, 5));
    }
}

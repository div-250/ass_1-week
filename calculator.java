
import java.util.Scanner;

public class calculator {

    public static double add(double a, double b) {
        return a + b;
    }

    public static double subtract(double a, double b) {
        return a - b;
    }

    public static double multiply(double a, double b) {
        return a * b;
    }

    public static double divide(double a, double b) {
        if (b == 0) {
            System.out.println("Error: Division by zero is not allowed!");
            return 0;
        }
        return a / b;
    }

    public static void displayResults(double num1, double num2) {
        System.out.println(num1 + " + " + num2 + " = " + add(num1, num2));
        System.out.println(num1 + " - " + num2 + " = " + subtract(num1, num2));
        System.out.println(num1 + " * " + num2 + " = " + multiply(num1, num2));
        System.out.println(num1 + " / " + num2 + " = " + divide(num1, num2));
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== Simple Calculator Program ===");
        System.out.println();

        System.out.println("Example with hardcoded values (10.5 and 2.5):");
        displayResults(10.5, 2.5);

        for (;;) {
            System.out.println("Enter two numbers (or type 'quit' to exit):");
            System.out.print("First number: ");
            String input1 = scanner.next();

            if (input1.equalsIgnoreCase("quit")) {
                break;
            }

            System.out.print("Second number: ");
            String input2 = scanner.next();

            if (input2.equalsIgnoreCase("quit")) {
                break;
            }

            double num1 = Double.parseDouble(input1);
            double num2 = Double.parseDouble(input2);
            displayResults(num1, num2);
        }

        System.out.println("Thank you for using Simple Calculator!");
        scanner.close();
    }
}

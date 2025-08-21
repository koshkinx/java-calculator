import java.util.Scanner;

public class Calculator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== Simple Java Calculator ===");

        while (true) {
            System.out.print("Enter first number (or type 'exit' to quit): ");
            if (scanner.hasNextDouble()) {
                double num1 = scanner.nextDouble();

                System.out.print("Enter an operator (+, -, *, /): ");
                String operator = scanner.next();

                System.out.print("Enter second number: ");
                if (scanner.hasNextDouble()) {
                    double num2 = scanner.nextDouble();
                    double result;

                    switch (operator) {
                        case "+":
                            result = num1 + num2;
                            System.out.println("Result: " + result);
                            break;
                        case "-":
                            result = num1 - num2;
                            System.out.println("Result: " + result);
                            break;
                        case "*":
                            result = num1 * num2;
                            System.out.println("Result: " + result);
                            break;
                        case "/":
                            if (num2 != 0) {
                                result = num1 / num2;
                                System.out.println("Result: " + result);
                            } else {
                                System.out.println("Error: Division by zero!");
                            }
                            break;
                        default:
                            System.out.println("Invalid operator!");
                    }
                } else {
                    System.out.println("Invalid input! Please enter a number.");
                    scanner.next(); // clear buffer
                }

            } else {
                String exitCommand = scanner.next();
                if (exitCommand.equalsIgnoreCase("exit")) {
                    System.out.println("Calculator closed. Goodbye!");
                    break;
                } else {
                    System.out.println("Invalid input! Please enter a number or 'exit'.");
                }
            }
            System.out.println("--------------------------");
        }

        scanner.close();
    }
}

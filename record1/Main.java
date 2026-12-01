import java.util.Scanner;

public class Main{
    public static void main(String[] args){

        Scanner input = new Scanner(System.in);
        Integer num1;
        Integer num2;

        System.out.println("Enter first number:");
        num1 = Integer.parseInt(input.nextLine());

        System.out.println("Enter second number:");
        num2 = Integer.parseInt(input.nextLine());

        System.out.println("Enter operator (+, -, *, /):");
        String operator = input.nextLine();

        if (num1 == null || num2 == null || operator == null) {
            System.out.println("Missing parameter: num1=" + num1 + ", num2=" + num2 + ", operator=" + operator);
            return;
        }

        System.out.println("Calculating: " + num1 + " " + operator + " " + num2);

        switch (operator) {
            case "+":
                System.out.println("Result: " + (num1 + num2));
                break;
            case "-":
                System.out.println("Result: " + (num1 - num2));
                break;
            case "*":
                System.out.println("Result: " + (num1 * num2));
                break;
            case "/":
                System.out.println("Result: " + ((num2 != 0) ? num1 / num2 : "Error: Number cannot be divided by zero")); // Avoid division by zero
                break;
            default:
                System.out.println("Invalid operator: " + operator);
        }
    }    
}
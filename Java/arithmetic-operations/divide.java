import java.util.Scanner;
public class divideTwoNumbers {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter the first number: ");
        int number1 = input.nextInt();

        System.out.print("Enter the second number: ");
        int number2 = input.nextInt();
        if (number2 != 0) {
            System.out.println("The dividend of " + number1 + " and " + number2 + " is " + (number1 / number2) + ".");
        } else {
            System.out.println("Error: Cannot divide by zero.");
        }
    }
}

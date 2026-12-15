import java.util.Scanner;
public class sumOfTwoNumbers {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter the first number: ");
        int number1 = scanner.nextInt();

        System.out.print("Enter the second number: ");
        int number2 = scanner.nextInt();

        int sumResult = number1 + number2;
        System.out.println("The sum of " + number1 + " and " + number2 + " is: " + sumResult);
        
        scanner.close();
    }
}

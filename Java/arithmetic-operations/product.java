import java.util.Scanner;
public class productOfTwoNumbers {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter the first number: ");
        int number1 = input.nextInt();

        System.out.print("Enter the second number: ");
        int number2 = input.nextInt();

        int productResult = number1 * number2;
        System.out.println("The product of " + number1 + " and " + number2 + " is " + productResult + ".");
    }
}

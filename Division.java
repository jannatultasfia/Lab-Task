import java.util.Scanner;
import java.util.InputMismatchException;

class Division {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int num1 = 0, num2 = 0, size = 0, index = 0;
        boolean hasError = false;

        try {
            System.out.print("Enter first integer: ");
            num1 = scanner.nextInt();
            System.out.print("Enter second integer: ");
            num2 = scanner.nextInt();
            System.out.print("Enter array size: ");
            size = scanner.nextInt();
            System.out.print("Enter index to store the first integer: ");
            index = scanner.nextInt();
        } catch (InputMismatchException e) {
            System.out.println("InputMismatchException caught");
            hasError = true;
        }

        int[] arr = new int[size > 0 ? size : 1];

        try {
            arr[index] = num1;
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("ArrayIndexOutOfBoundsException caught");
            hasError = true;
        }

        try {
            int result = num1 / num2;
            if (!hasError) {
                System.out.println("Division Result: " + result);
            }
        } catch (ArithmeticException e) {
            System.out.println("ArithmeticException caught");
            hasError = true;
        }

        if (!hasError) {
            System.out.println("Stored value: " + arr[index]);
        }

        scanner.close();
    }
}

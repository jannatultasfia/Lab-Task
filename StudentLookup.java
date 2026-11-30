import java.util.Scanner;
import java.util.InputMismatchException;

class StudentLookup {
    public static void main(String[] args) {
        String[] students = {"ABC", "BCE", null, "CDA"};
        Scanner scanner = new Scanner(System.in);

        try {
            System.out.print("Enter an index (0-3): ");
            int index = scanner.nextInt();
            String name = students[index];
            System.out.println("Name: " + name);
            System.out.println("Number of letters: " + name.length());
        } catch (InputMismatchException e) {
            System.out.println("Error: Index is not a number");
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Error: Index outside 0-3");
        } catch (NullPointerException e) {
            System.out.println("Error: The entry is null");
        } finally {
            System.out.println("Lookup finished");
        }

        scanner.close();
    }
}

package unit3;
import java.util.Scanner;
public class ConsoleInputDemo {
    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            if (input.hasNextInt()) {
                System.out.println("Number: " + input.nextInt());
            } else {
                System.err.println("Enter a whole number.");
            }
        }
    }
}

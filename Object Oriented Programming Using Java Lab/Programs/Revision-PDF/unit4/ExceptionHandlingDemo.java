package unit4;
public class ExceptionHandlingDemo {
    static int divide(int numerator, int denominator) throws ArithmeticException {
        if (denominator == 0) {
            throw new ArithmeticException("Cannot divide by zero.");
        }
        return numerator / denominator;
    }
    public static void main(String[] args) {
        int numerator = 10;
        int denominator = 0;
        try {
            System.out.println(divide(numerator, denominator));
        } catch (ArithmeticException exception) {
            System.out.println(exception.getMessage());
        } finally {
            System.out.println("Division example finished.");
        }
    }
}

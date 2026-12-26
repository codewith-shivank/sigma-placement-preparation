package unit4;
public class CustomExceptionDemo {
    static class InvalidMarks extends Exception {
        InvalidMarks(String message) { super(message); }
    }
    static void check(int marks) throws InvalidMarks {
        if (marks < 0 || marks > 100) {
            throw new InvalidMarks("Invalid marks");
        }
        System.out.println("Valid marks");
    }
    public static void main(String[] args) {
        try {
            check(80);
            check(110);
        } catch (InvalidMarks error) {
            System.out.println(error.getMessage());
        }
    }
}

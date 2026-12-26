package unit1;
public class WrapperArgsDemo {
    public static void main(String[] args) {
        if (args.length != 1) {
            System.out.println("Usage: java WrapperArgsDemo 12");
            return;
        }
        try {
            int number = Integer.parseInt(args[0]);   // Text to primitive int.
            Integer boxed = number;                   // Autoboxing.
            System.out.println(boxed + 1L);           // Arithmetic unboxes it.
        } catch (NumberFormatException exception) {
            System.out.println("Enter one valid int.");
        }
    }
}

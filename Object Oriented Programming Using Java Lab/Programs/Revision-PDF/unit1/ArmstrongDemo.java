package unit1;
public class ArmstrongDemo {
    public static void main(String[] args) {
        for (int number = 1; number <= 100; number++) {
            int digits = String.valueOf(number).length();
            int sum = 0;
            for (int rest = number; rest > 0; rest /= 10) {
                int digit = rest % 10;               // Extract the last digit.
                sum += (int) Math.pow(digit, digits);
            }
            if (sum == number) {
                System.out.println(number);
            }
        }
    }
}

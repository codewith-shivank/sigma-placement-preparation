package unit1;
public class LoopsControlDemo {
    public static void main(String[] args) {
        for (int number = 1; number <= 3; number++) {
            if (number % 2 == 0) System.out.println(number + " is even");
            else System.out.println(number + " is odd");
        }
        int count = 3;
        while (count > 0) System.out.println("Countdown: " + count--);
        int value = 1;
        do {
            System.out.println("do-while: " + value);
            value++;
        } while (value <= 2);
    }
}

package unit1;
public class FactorialDemo {
    public static void main(String[] args) {
        int number = 5;
        long product = 1;   // Multiplicative identity; also gives 0! = 1.
        for (int factor = 2; factor <= number; factor++) {
            product *= factor;
        }
        System.out.println(product);
    }
}

import java.math.BigInteger;
import java.util.Scanner;

class PascalTringle {

    public static void main(String[] args) {
        Scanner scn = new Scanner(System.in);
        int lines = scn.nextInt();

        for (int row = 1; row <= lines; row++) {
            int n = row - 1;
            BigInteger coefficient = BigInteger.ONE;

            for (int col = 1; col <= row; col++) {
                System.out.print(coefficient + " ");
                coefficient = coefficient.multiply(BigInteger.valueOf(n - col + 1))
                                         .divide(BigInteger.valueOf(col));
            }

            System.out.println();
        }
    }
}

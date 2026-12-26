package unit1;
public class ArraysDemo {
    public static void main(String[] args) {
        int[] scores = {10, 20, 30};
        for (int score : scores) {
            System.out.print(score + " ");
        }
        int[][] matrix = {{1, 2}, {3, 4}};
        System.out.println(matrix[1][0]);
    }
}

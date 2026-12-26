package unit2;
public class MethodsDemo {
    static int add(int first, int second) {
        return first + second;
    }
    static int add(int first, int second, int third) {
        return add(first, second) + third;
    }
    public static void main(String[] args) {
        System.out.println("Sum: " + add(4, 6));
        System.out.println("Sum: " + add(4, 6, 2));
    }
}

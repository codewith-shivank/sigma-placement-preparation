package unit1;
public class StringBufferDemo {
    public static void main(String[] args) {
        System.out.println(new StringBuffer("Hello").append(" Java"));
        System.out.println(new StringBuffer("Hello").insert(0, "Hi "));
        System.out.println(new StringBuffer("Hello").replace(0, 5, "Java"));
        System.out.println(new StringBuffer("Hello").delete(0, 2));
        System.out.println(new StringBuffer("Hello").reverse());
    }
}

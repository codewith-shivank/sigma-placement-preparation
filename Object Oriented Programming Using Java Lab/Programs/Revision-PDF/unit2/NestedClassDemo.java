package unit2;
public class NestedClassDemo {
    private String subject = "Java";
    class Inner {
        void show() {
            System.out.println("Inner: " + subject); // Reads its enclosing object's field.
        }
    }
    static class Nested {
        void show() {
            System.out.println("Static nested: no outer object needed");
        }
    }
    public static void main(String[] args) {
        NestedClassDemo outer = new NestedClassDemo();
        outer.new Inner().show();
        new NestedClassDemo.Nested().show();
    }
}

package unit2;
public class ConstructorOverloadingDemo {
    static class Book {
        String title;
        Book() {
            this("Unknown"); // Reuse the constructor that sets the title.
        }
        Book(String title) {
            this.title = title;
        }
    }
    public static void main(String[] args) {
        System.out.println(new Book().title);
        System.out.println(new Book("Java").title);
    }
}

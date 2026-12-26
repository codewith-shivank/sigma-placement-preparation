package unit3;
public class SuperKeywordDemo {
    static class Parent {
        void showMessage() {
            System.out.println("Parent message");
        }
    }
    static class Child extends Parent {
        @Override
        void showMessage() {
            super.showMessage(); // Explicitly reuse the parent's version first.
            System.out.println("Child message");
        }
    }
    public static void main(String[] args) {
        Parent speaker = new Child();
        speaker.showMessage(); // Runtime selects Child's override.
    }
}

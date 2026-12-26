package unit2;
public class ClassAndObjectDemo {
    static class Student {
        String name;
        int marks;
        void showDetails() {
            System.out.println(name + " scored " + marks);
        }
    }
    public static void main(String[] args) {
        Student student = new Student(); // The reference points to a new Student object.
        student.name = "Asha";
        student.marks = 88;
        student.showDetails();
    }
}

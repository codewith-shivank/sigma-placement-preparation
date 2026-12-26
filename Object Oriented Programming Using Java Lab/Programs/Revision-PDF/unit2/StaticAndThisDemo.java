package unit2;
public class StaticAndThisDemo {
    static class Student {
        static int studentCount = 0;
        String name;
        Student(String name) {
            this.name = name; // Field of this particular student.
            studentCount++;  // One counter shared by all students.
        }
    }
    public static void main(String[] args) {
        Student first = new Student("Asha");
        Student second = new Student("Ravi");
        System.out.println(first.name);
        System.out.println(second.name);
        System.out.println("Students created: " + Student.studentCount);
    }
}

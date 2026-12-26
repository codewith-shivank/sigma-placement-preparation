package unit2;
public class ObjectReferenceDemo {
    private final int marks;
    private static int count;
    ObjectReferenceDemo(int marks) {
        this.marks = marks;
        count++;
    }
    ObjectReferenceDemo copy() { return new ObjectReferenceDemo(marks); }
    static void printMarks(ObjectReferenceDemo record) { System.out.println(record.marks); }
    public static void main(String[] args) {
        ObjectReferenceDemo original = new ObjectReferenceDemo(90);
        ObjectReferenceDemo duplicate = original.copy();
        printMarks(duplicate);
        System.out.println("Same object: " + (original == duplicate));
        System.out.println("Records created: " + count);
    }
}

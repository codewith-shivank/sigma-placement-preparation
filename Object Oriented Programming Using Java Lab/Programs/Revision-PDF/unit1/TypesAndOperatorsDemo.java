package unit1;
public class TypesAndOperatorsDemo {
    public static void main(String[] args) {
        int marks = 17;           // keyword: int; identifier: marks; literal: 17
        double widened = marks;   // Widening needs no cast.
        int whole = (int) 10.5;   // Narrowing drops the fractional part.
        System.out.println(widened + ", " + whole);
        System.out.println(marks / 5 + " remainder " + marks % 5);
        System.out.println(marks >= 10 && marks <= 20 ? "In range" : "Outside");
        marks += 2;
        marks++;
        System.out.println(marks);        // 17 + 2 + 1
        System.out.println(1 << 3);       // Shift binary 1 left by three places.
    }
}

package unit3;
public class AbstractAndFinalDemo {
    abstract static class Shape {
        abstract double area();
        final void printArea() { System.out.println(area()); }
    }
    static final class Circle extends Shape {
        final double radius;
        Circle(double radius) { this.radius = radius; }
        @Override double area() { return Math.PI * radius * radius; }
    }
    public static void main(String[] args) {
        Shape circle = new Circle(3);
        circle.printArea();
    }
}

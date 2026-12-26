public class InterfaceDemo {
    interface Printable { void print(); }
    interface Titled { String title(); }
    interface Document extends Printable, Titled {}
    static class Report implements Document {
        @Override
        public void print() {
            System.out.println("Printing the report.");
        }
        @Override
        public String title() {
            return "Lab report";
        }
    }
    public static void main(String[] args) {
        Document report = new Report();
        report.print();
        System.out.println(report.title());
    }
}

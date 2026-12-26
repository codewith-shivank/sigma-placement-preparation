import java.awt.*;
public class AwtControlsDemo {
    public static void main(String[] args) {
        Frame f = new Frame("AWT Controls");
        f.setLayout(new GridLayout(0, 2));
        f.add(new Label("Name:")); f.add(new TextField(15));
        f.add(new Label("Notes:")); f.add(new TextArea(2, 15));
        f.add(new Checkbox("Student"));
        CheckboxGroup group = new CheckboxGroup();
        f.add(new Checkbox("AM", group, true)); f.add(new Checkbox("PM", group, false));
        Choice course = new Choice(); course.add("Java"); course.add("SQL"); f.add(course);
        List days = new List(2); days.add("Monday"); days.add("Friday"); f.add(days);
        f.add(new Button("Submit")); f.pack(); f.setVisible(true);
    }
}

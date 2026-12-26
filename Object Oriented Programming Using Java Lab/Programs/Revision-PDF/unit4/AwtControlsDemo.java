package unit4;
import java.awt.*;
public class AwtControlsDemo {
    public static void main(String[] args) {
        Frame f = new Frame("AWT Controls");
        f.setLayout(new GridLayout(0, 2));
        f.add(new Label("Name:")); f.add(new TextField(15));
        f.add(new Label("Notes:")); f.add(new TextArea(2, 15));
        f.add(new Checkbox("Student"));
        CheckboxGroup g = new CheckboxGroup();
        f.add(new Checkbox("AM", g, true)); f.add(new Checkbox("PM", g, false));
        Choice c = new Choice(); c.add("Java"); c.add("SQL"); f.add(c);
        List d = new List(2); d.add("Monday"); d.add("Friday"); f.add(d);
        f.pack(); f.setVisible(true);
    }
}

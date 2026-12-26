package unit4;
import java.awt.*;
public class LayoutManagersDemo {
    public static void main(String[] args) {
        Frame frame = new Frame("Layouts");
        frame.setLayout(new GridLayout(2, 1));
        frame.add(new Button("Button 1"));
        frame.add(new Button("Button 2"));
        frame.setSize(300, 200);
        frame.setVisible(true);
    }
}

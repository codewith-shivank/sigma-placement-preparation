import java.awt.*;
import java.awt.event.*;
public class EventHandlingDemo {
    public static void main(String[] args) {
        Frame f = new Frame("Button Event");
        Label label = new Label("Click");
        Button button = new Button("Click");
        button.addActionListener(e -> label.setText("Button clicked!"));
        f.setLayout(new FlowLayout()); f.add(label); f.add(button);
        f.setSize(250, 120); f.setVisible(true);
    }
}

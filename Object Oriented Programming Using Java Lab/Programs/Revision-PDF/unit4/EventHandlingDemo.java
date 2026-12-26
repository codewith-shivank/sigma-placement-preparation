package unit4;
import java.awt.*;
import java.awt.event.*;
class ButtonClickDemo implements ActionListener {
    ButtonClickDemo() {
        Frame f = new Frame("Example");
        Button b = new Button("Click");
        b.addActionListener(this);
        f.add(b);
        f.setSize(300, 200);
        f.setVisible(true);
    }
    public void actionPerformed(ActionEvent e) {
        System.out.println("Button Clicked");
    }
    public static void main(String[] args) {
        new ButtonClickDemo();
    }
}

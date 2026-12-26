package unit4;

import java.awt.*;
import java.awt.event.*;

class MouseKeyboardEventsApp {
    public static void main(String[] args) {
        Frame f = new Frame();

        f.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                System.out.println("Mouse Clicked");
            }
        });

        f.addKeyListener(new KeyAdapter() {
            public void keyPressed(KeyEvent e) {
                System.out.println("Key Pressed");
            }
        });

        f.setSize(300, 300);
        f.setVisible(true);
    }
}
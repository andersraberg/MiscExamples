package se.anders_raberg.swing_test.swing7;

import java.awt.BorderLayout;

import javax.swing.JFrame;

public class MainFrame extends JFrame {
    private static final long serialVersionUID = 1L;

    public MainFrame() {
        super("Hello World");
        setLayout(new BorderLayout());
        TextPanel textPanel = new TextPanel();
        Toolbar toolbar = new Toolbar(textPanel::appendText);
        ButtonPanel buttonPanel = new ButtonPanel();
        add(toolbar, BorderLayout.NORTH);
        add(textPanel, BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);
    }

}

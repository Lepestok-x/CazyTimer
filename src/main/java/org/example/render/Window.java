package org.example.render;

import javax.swing.*;
public class Window extends JFrame {
    public Window(Render render) {
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setTitle("CazyTimer");
        this.add(render);
        this.pack();
        this.setLocationRelativeTo(null);
        this.setResizable(false);
        this.setVisible(true);
    }
}

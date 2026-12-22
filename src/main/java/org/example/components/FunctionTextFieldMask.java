package org.example.components;

import org.example.math.Vector2;

import javax.swing.*;
import javax.swing.text.MaskFormatter;
import java.awt.*;
import java.text.ParseException;

public class FunctionTextFieldMask {
    private final MaskFormatter formatter = new MaskFormatter("##:##:##");
    private final JFormattedTextField jFormattedTextField = new JFormattedTextField(formatter);
    private final JLabel step = new JLabel("0");
    public FunctionTextFieldMask() throws ParseException {
       this.formatter.setPlaceholderCharacter('0');
       this.jFormattedTextField.setText("00:00:00");
       this.jFormattedTextField.setPreferredSize(new Dimension(230, 50));
       this.jFormattedTextField.setFont(new Font("Arial", Font.PLAIN, 50));
       this.jFormattedTextField.setHorizontalAlignment(JTextField.CENTER);
       this.jFormattedTextField.setBackground(new Color(14, 14, 14, 105));
       this.jFormattedTextField.setForeground(Color.WHITE);
       this.jFormattedTextField.setBorder(null);
       this.jFormattedTextField.setCaretColor(Color.WHITE);
       this.jFormattedTextField.requestFocusInWindow();
       this.jFormattedTextField.setVisible(false);
       this.step.setFont(new Font("Arial", Font.PLAIN, 30));
       this.step.setForeground(new Color(224, 21, 21));
    }
    public void setVisible(boolean visible) {
        this.jFormattedTextField.setVisible(visible);
    }
    public JFormattedTextField getjFormattedTextField() {
        return jFormattedTextField;
    }

    public JLabel getStep() {
        return step;
    }
}

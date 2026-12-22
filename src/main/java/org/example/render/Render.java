package org.example.render;

import org.example.components.FieldNumber;
import org.example.components.FunctionTextFieldMask;
import org.example.logic.ArcProgress;
import org.example.math.DetectorBorder;
import org.example.math.HitBox;
import javax.swing.*;
import java.awt.*;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.geom.Arc2D;
import java.text.ParseException;
import java.util.HashMap;
import java.util.Map;

public class Render extends JPanel  {
    private static final Map<RenderingHints.Key, Object> hints = new HashMap<>();
    private final BasicStroke basicStroke;
    private final BasicStroke baseStroke;
    private final ArcProgress arc;
    private final Color colorArc, colorLine, colorLineA, colorHitBox, colorHitBoxMouse;
    private final Arc2D.Float shape, shapeLine;
    private final FieldNumber fieldNumber;
    private final HitBox hitBoxField, hitBoxMouse;
    private final FunctionTextFieldMask fieldMask;
    private final int length;
    static {
        hints.put(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        hints.put(RenderingHints.KEY_STROKE_CONTROL, RenderingHints.VALUE_STROKE_PURE);
        hints.put(RenderingHints.KEY_ALPHA_INTERPOLATION, RenderingHints.VALUE_ALPHA_INTERPOLATION_QUALITY);
    }
    public Render(ArcProgress arc, FieldNumber fieldNumber, HitBox hitBox, HitBox hitBoxMouse, FunctionTextFieldMask fieldMask) throws ParseException {
        this.arc = arc;
        this.fieldNumber = fieldNumber;
        this.hitBoxField = hitBox;
        this.hitBoxMouse = hitBoxMouse;
        this.fieldMask = fieldMask;
        this.basicStroke = new BasicStroke(15f);
        this.baseStroke = new BasicStroke(1f);
        this.colorArc = new Color(7, 51, 1);
        this.colorLine = new Color(188, 241, 188);
        this.colorLineA = new Color(22, 55, 1);
        this.colorHitBox = new Color(0, 0, 0, 0);
        this.colorHitBoxMouse = new Color(0, 0, 0, 0);
        this.shape = new Arc2D.Float();
        this.shapeLine = new Arc2D.Float();
        this.setBackground(new Color(14, 14, 14, 105));
        this.setLayout(new GridBagLayout());
        this.setFocusable(true);
        this.requestFocusInWindow();
        this.length = fieldNumber.getNumbers().length - 1;
    }
    public void onMouseListener() {
        this.addMouseMotionListener(new MouseAdapter() {
            @Override
            public void mouseDragged(MouseEvent e) {
                super.mouseDragged(e);
                hitBoxMouse.setX(e.getX());
                hitBoxMouse.setY(e.getY());
            }
            @Override
            public void mouseMoved(MouseEvent e) {
                super.mouseMoved(e);
                hitBoxMouse.setX(e.getX());
                hitBoxMouse.setY(e.getY());
            }
        });
        this.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                super.mouseClicked(e);
                if(DetectorBorder.isDetected && !DetectorBorder.isRunTime) {
                    DetectorBorder.isClickInPanel = true;
                    DetectorBorder.isVisible = false;
                    fieldMask.setVisible(true);
                    revalidate();
                    String hour = fieldNumber.getNumbers()[length];
                    String minute = fieldNumber.getNumbers()[length - 2];
                    String seconds = fieldNumber.getNumbers()[length - 4];
                    fieldMask.getjFormattedTextField().setText(String.format("%2s:%2s:%2s", seconds, minute, hour));
                }
                if(!DetectorBorder.isDetected) {
                    DetectorBorder.isClickInPanel = false;
                    fieldMask.setVisible(false);
                    revalidate();
                    JFormattedTextField text = fieldMask.getjFormattedTextField();
                    String[] timeEdited = text.getText().split(":");
                    String hour = (!timeEdited[0].isEmpty()) ? timeEdited[0] : FieldNumber.ZERO;
                    String minute = (!timeEdited[1].isEmpty()) ? timeEdited[1] : FieldNumber.ZERO;
                    String seconds = (!timeEdited[2].isEmpty()) ? timeEdited[2] : FieldNumber.ZERO;
                    minute = (minute.equals("99")) ? "59" : minute;
                    seconds = (seconds.equals("99")) ? "59" : seconds;
                    fieldNumber.addInFieldNumbers(seconds, minute, hour);
                }
            }
        });
        fieldMask.getjFormattedTextField().addKeyListener(new KeyAdapter() {
            @Override
            public void keyReleased(KeyEvent e) {
                super.keyReleased(e);
                if(KeyEvent.VK_ENTER == e.getKeyCode()) {
                    DetectorBorder.isClickInPanel = false;
                    fieldMask.setVisible(false);
                    revalidate();
                    JFormattedTextField text = fieldMask.getjFormattedTextField();
                    String[] timeEdited = text.getText().split(":");
                    String hour = (!timeEdited[0].isEmpty()) ? timeEdited[0] : FieldNumber.ZERO;
                    String minute = (!timeEdited[1].isEmpty()) ? timeEdited[1] : FieldNumber.ZERO;
                    String seconds = (!timeEdited[2].isEmpty()) ? timeEdited[2] : FieldNumber.ZERO;
                    minute = (minute.equals("99")) ? "59" : minute;
                    seconds = (seconds.equals("99")) ? "59" : seconds;
                    fieldNumber.addInFieldNumbers(seconds, minute, hour);
                }
            }
        });
    }
    @Override
    public void paintComponent(Graphics graphics) {
        super.paintComponent(graphics);
        Graphics2D graphics2D = (Graphics2D) graphics;
        graphics2D.setRenderingHints(hints);
        graphics2D.setStroke(basicStroke);
        graphics2D.setColor(colorLine);
        shapeLine.setArc(arc.getX(), arc.getY(), arc.getWidth(), arc.getHeight(), 90, 360, Arc2D.OPEN);
        graphics2D.draw(shapeLine);
        graphics2D.setStroke(baseStroke);

        graphics2D.setStroke(basicStroke);
        graphics2D.setColor(colorArc);
        shape.setArc(arc.getX(), arc.getY(), arc.getWidth(), arc.getHeight(), arc.getAngle(), arc.getProgress(), Arc2D.OPEN);
        graphics2D.draw(shape);
        graphics2D.setStroke(baseStroke);
        graphics2D.setColor(Color.WHITE);
        FontMetrics metrics = graphics2D.getFontMetrics(fieldNumber.getFont());
        String fullText = String.join("", fieldNumber.getNumbers());
        int textWidth = metrics.stringWidth(fullText);
        int centerX = fieldNumber.getX() - (textWidth / 2);
        int centerY = fieldNumber.getY() + (metrics.getAscent() - metrics.getDescent()) / 2;
        graphics2D.setFont(fieldNumber.getFont());
        if(!DetectorBorder.isClickInPanel || DetectorBorder.isVisible) {
            graphics.drawString(fullText, centerX, centerY);
        }
        graphics2D.setColor(colorLineA);
        graphics2D.fillRect(centerX, centerY + 10, textWidth, 3);
        graphics.setColor(Color.RED);
        graphics2D.setColor(colorHitBox);
        graphics2D.fillRect(hitBoxField.getX(), hitBoxField.getY(), hitBoxField.getWidth(), hitBoxField.getHeight());
        graphics2D.setColor(colorHitBoxMouse);
        graphics2D.fillRect(hitBoxMouse.getX(), hitBoxMouse.getY(), hitBoxMouse.getWidth(), hitBoxMouse.getHeight());
        Toolkit.getDefaultToolkit().sync();
    }

    public void addElement(JComponent component, int offsetX, int offsetY, GridBagConstraints constraints) {
        constraints.gridx = 0;
        constraints.gridy = 0;
        constraints.anchor = GridBagConstraints.CENTER;
        constraints.insets = new Insets(
            offsetY > 0 ? offsetY * 2 : 0,
            offsetX > 0 ? offsetX * 2 : 0,
            offsetY < 0 ? -offsetY * 2 : 0,
            offsetX < 0 ? -offsetX * 2 : 0
        );
        this.add(component, constraints);
    }
}


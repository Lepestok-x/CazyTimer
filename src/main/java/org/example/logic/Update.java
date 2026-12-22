package org.example.logic;
import org.example.components.FieldNumber;
import org.example.components.FunctionButton;
import org.example.math.DetectorBorder;
import org.example.math.HitBox;

import javax.swing.*;
import java.awt.*;

public class Update {
    private final ArcProgress arc;
    private final FieldNumber fieldNumber;
    private final FunctionButton functionButton;
    private final HitBox hitBox, hitBoxMouse;
    private long lastTime;
    private double millisSeconds;
    private int length;
    private double totalMillis;
    private int tick;
    public Update(ArcProgress arc, FieldNumber fieldNumber, FunctionButton functionButton, HitBox hitBox, HitBox hitBoxMouse, float width, float height) {
        this.arc = arc;
        this.fieldNumber = fieldNumber;
        this.functionButton = functionButton;
        this.hitBox = hitBox;
        this.hitBoxMouse = hitBoxMouse;
        arc.setX((width - arc.getWidth()) / 2f);
        arc.setY((height - arc.getHeight() - 100) / 2f);
        fieldNumber.setX((int) ((width - fieldNumber.getFont().getSize() + 55) / 2f));
        fieldNumber.setY((int) ((height - fieldNumber.getFont().getSize() - 50) / 2f));
        hitBox.setX(((int) ((width - hitBox.getWidth()) / 2f)));
        hitBox.setY(((int) ((height - hitBox.getHeight() - 90) / 2f)));
        this.length = fieldNumber.getNumbers().length - 1;
    }
    public void update() {
        DetectorBorder.isDetected = DetectorBorder.isBorder(hitBoxMouse.getVector(), hitBox.getVector());

        if(DetectorBorder.isReset) {
            DetectorBorder.isRunTime = false;
            arc.setProgress(.0f);
            DetectorBorder.isReset = false;
        }

        if(!functionButton.isRunning()) return;
        this.lastTime = functionButton.getNanoTime();
        long endTime = System.nanoTime();
        final double deltaTime = (endTime - lastTime) / 1_000_000_000.D;
        functionButton.setNanoTime(endTime);
        double millis = (functionButton.getMillisSeconds() - deltaTime);
        this.totalMillis = functionButton.getTotalMillis();
        functionButton.setMillisSeconds(millis);
        if(millis < 0) {
            functionButton.setRunning(false);
            functionButton.isEnable(true);
            millis = 0;
        }
        float progress = (totalMillis > .0f) ? (float) (-360 * (millis / totalMillis)) : .0f;
        int totalSec = (int)Math.ceil(millis);
        int hour = (totalSec / 3600);
        int minute = (totalSec % 3600) / 60;
        int second = (totalSec % 60);
        fieldNumber.getNumbers()[length] = String.format("%02d", second);
        fieldNumber.getNumbers()[length - 2] = String.format("%02d", minute);
        fieldNumber.getNumbers()[length - 4] = String.format("%02d", hour);
        arc.setProgress(progress);
    }

}

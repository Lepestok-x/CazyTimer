package org.example.components;
import org.example.math.DetectorBorder;
import javax.swing.*;
import java.awt.*;

public class FunctionButton {
    private final FieldNumber fieldNumber;
    private final FunctionTextFieldMask functionTextFieldMask;
    private final JButton start = new JButton("START");
    private final JButton stop = new JButton("STOP");
    private final JButton reset = new JButton("RESET");
    private final JButton seconds = new JButton("+0:30");
    private final JButton minute = new JButton("+1:00");
    private final JButton minuteFive = new JButton("+5:00");
    private final JButton step = new JButton("+1");
    private final JButton downStep = new JButton("-1");
    private final Font font = new Font("Arial", Font.PLAIN, 12);
    private final int secondsNumber = 30;
    private final int minuteNumber = 1;
    private final int minuteFiveNumber = 5;
    private int valueS, valueM, valueH;
    private double millisSeconds, totalMillis;
    private boolean isRunning = false, isTimeUpdate = true;
    private int index = 0;
    private long nanoTime;
    private int stepCount = 0;
    public FunctionButton(FunctionTextFieldMask functionTextFieldMask, FieldNumber fieldNumber) {
        this.fieldNumber = fieldNumber;
        this.functionTextFieldMask = functionTextFieldMask;
        this.start.setPreferredSize(new Dimension(380, 50));
        this.stop.setPreferredSize(new Dimension(185,40));
        this.reset.setPreferredSize(new Dimension(185, 40));
        this.step.setPreferredSize(new Dimension(50, 20));
        this.downStep.setPreferredSize(new Dimension(50, 20));
        this.step.setFont(font);
        this.downStep.setFont(font);
        this.downStep.setFocusable(false);
        this.step.setFocusable(false);
        this.start.setFocusable(false);
        this.seconds.setFocusable(false);
        this.minute.setFocusable(false);
        this.minuteFive.setFocusable(false);
        this.reset.setFocusable(false);
        this.stop.setFocusable(false);
        this.stop.setVisible(false);
        this.reset.setVisible(false);
        this.start.setVisible(true);
        this.seconds.setVisible(false);
        this.minute.setVisible(false);
        this.minuteFive.setVisible(false);
    }

    public void onFunctionListener() {
       int length = fieldNumber.getNumbers().length - 1;
       this.seconds.addActionListener(event -> {
           this.valueS = Integer.parseInt(fieldNumber.getNumbers()[length]);
           this.valueS = (valueS + secondsNumber);
           this.valueM = ((valueM + indicator(valueS)));
           this.valueS = (valueS % 60);
           fieldNumber.getNumbers()[length] = String.format("%02d", valueS);
           this.valueH = (valueH + indicator(valueM));
           this.valueM = (valueM % 60);
           fieldNumber.getNumbers()[length - 2] = String.format("%02d", valueM);
           this.valueH = Math.min(99, valueH);
           fieldNumber.getNumbers()[length - 4] = String.format("%02d", valueH);
           this.nanoTime = System.nanoTime();
       });
       this.minute.addActionListener(event -> {
           this.valueM = Integer.parseInt(fieldNumber.getNumbers()[length - 2]);
           this.valueM = (valueM + minuteNumber);
           this.valueH = (valueH + indicator(valueM));
           this.valueM = (valueM % 60);
           fieldNumber.getNumbers()[length - 2] = String.format("%02d", valueM);
           this.valueH = Math.min(99, valueH);
           fieldNumber.getNumbers()[length - 4] = String.format("%02d", valueH);
           this.nanoTime = System.nanoTime();
       });
       this.minuteFive.addActionListener(event -> {
           this.valueM = Integer.parseInt(fieldNumber.getNumbers()[length - 2]);
           this.valueM = (valueM + minuteFiveNumber);
           this.valueH = (valueH + indicator(valueM));
           this.valueM = (valueM % 60);
           fieldNumber.getNumbers()[length - 2] = String.format("%02d", valueM);
           this.valueH = Math.min(99, valueH);
           fieldNumber.getNumbers()[length - 4] = String.format("%02d", valueH);
           this.nanoTime = System.nanoTime();
       });
       this.stop.addActionListener(event -> {
            this.isRunning = !isRunning;
            this.stop.setText((!isRunning) ? "START" : "STOP");
            this.functionTextFieldMask.setVisible(false);
            DetectorBorder.isVisible = true;
            DetectorBorder.isRunTime = !DetectorBorder.isRunTime;
       });

       this.reset.addActionListener(event -> {
           fieldNumber.getNumbers()[length] = String.format("%02d", valueS);
           fieldNumber.getNumbers()[length - 2] = String.format("%02d", valueM);
           fieldNumber.getNumbers()[length - 4] = String.format("%02d", valueH);
           this.start.setVisible(true);
           this.reset.setVisible(false);
           this.stop.setVisible(false);
           this.isRunning = false;
           DetectorBorder.isReset = true;
       });
        this.start.addActionListener(event -> {
            this.valueS = Integer.parseInt(fieldNumber.getNumbers()[length]);
            this.valueM = Integer.parseInt(fieldNumber.getNumbers()[length - 2]);
            this.valueH = Integer.parseInt(fieldNumber.getNumbers()[length - 4]);
            int value = (valueS + valueM + valueH);
            if(value != 0) {
                this.isRunning = true;
                this.stop.setText("STOP");
                this.start.setVisible(false);
                this.reset.setVisible(true);
                this.stop.setVisible(true);
                functionTextFieldMask.setVisible(false);
                DetectorBorder.isVisible = true;
                DetectorBorder.isRunTime = !DetectorBorder.isRunTime;
                if(isRunning) {
                    if (this.millisSeconds <= 0 || isTimeUpdate) {
                        this.millisSeconds = ((valueH * 3600D) + (valueM * 60D)) + valueS;
                        this.totalMillis = millisSeconds;
                        this.isTimeUpdate = true;
                    }
                    this.nanoTime = System.nanoTime();
                }
            }
        });
        this.step.addActionListener(event -> {
            this.stepCount = Math.min((stepCount + 1), 99);
            JLabel label = functionTextFieldMask.getStep();
            label.setText(String.valueOf(stepCount));
        });
        this.downStep.addActionListener(event -> {
            this.stepCount = Math.max((stepCount - 1), 0);
            JLabel label = functionTextFieldMask.getStep();
            label.setText(String.valueOf(stepCount));
        });
    }
    private int indicator(int value) {
        int maxNumber = 60;
        return (value / maxNumber);
    }
    public void isEnable(boolean isEnable) {
        seconds.setEnabled(isEnable);
        minute.setEnabled(isEnable);
        minuteFive.setEnabled(isEnable);
    }

    public JButton getStart() {
        return start;
    }

    public JButton getStop() {
        return stop;
    }

    public JButton getReset() {
        return reset;
    }

    public JButton getSeconds() {
        return seconds;
    }

    public JButton getMinute() {
        return minute;
    }

    public JButton getMinuteFive() {
        return minuteFive;
    }

    public boolean isRunning() {
        return isRunning;
    }

    public double getMillisSeconds() {
        return millisSeconds;
    }

    public void setMillisSeconds(double millisSeconds) {
        this.millisSeconds = millisSeconds;
    }

    public void setNanoTime(long nanoTime) {
        this.nanoTime = nanoTime;
    }

    public double getTotalMillis() {
        return totalMillis;
    }

    public void setRunning(boolean running) {
        isRunning = running;
    }

    public long getNanoTime() {
        return nanoTime;
    }

    public JButton getStep() {
        return step;
    }

    public JButton getDownStep() {
        return downStep;
    }
}

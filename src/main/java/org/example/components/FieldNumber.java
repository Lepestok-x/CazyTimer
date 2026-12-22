package org.example.components;

import java.awt.*;

public class FieldNumber {
    private final String[] numbers = {"00", ":", "00", ":", "00"};
    private int x, y;
    private final float width, height;
    private final Font font;
    public static final String ZERO = "00";
    private final int length = numbers.length - 1;
    public FieldNumber(int x, int y, float width, float height) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
        this.font = new Font("Arial", Font.PLAIN, 50);
    }
    public void addInFieldNumbers(String seconds, String minute, String hour) {
       numbers[length] = seconds;
       numbers[length - 2] = minute;
       numbers[length - 4] = hour;
    }

    public String[] getNumbers() {
        return numbers;
    }

    public int getX() {
        return x;
    }

    public void setX(int x) {
        this.x = x;
    }

    public int getY() {
        return y;
    }

    public void setY(int y) {
        this.y = y;
    }

    public float getWidth() {
        return width;
    }

    public float getHeight() {
        return height;
    }
    public Font getFont() {
        return font;
    }
}


package org.example.math;

public class HitBox {
    private final Vector2 vector;
    public HitBox(int x, int y, int width, int height) {
        this.vector = new Vector2(x, y, width, height);
    }

    public int getX() {
        return vector.getX();
    }

    public void setX(int x) {
        vector.setX(x);
    }

    public int getY() {
        return vector.getY();
    }

    public void setY(int y) {
        vector.setY(y);
    }

    public int getWidth() {
        return vector.getWidth();
    }

    public void setWidth(int width) {
        this.vector.setWidth(width);
    }

    public int getHeight() {
        return vector.getHeight();
    }

    public void setHeight(int height) {
        vector.setHeight(height);
    }

    public Vector2 getVector() {
        return vector;
    }
}

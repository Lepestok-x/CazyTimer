package org.example.math;

public class DetectorBorder {
    public static boolean isDetected;
    public static boolean isClickInPanel;
    public static boolean isVisible;
    public static boolean isRunTime = false;
    public static boolean isReset = false;
    public static boolean isBorder(Vector2 vectorA, Vector2 vectorB) {
        boolean isX = vectorA.getX() < vectorB.getX() + vectorB.getWidth() && vectorA.getX() + vectorA.getWidth() > vectorB.getX();
        boolean isY = vectorA.getY() < vectorB.getY() + vectorB.getHeight() && vectorA.getY() + vectorA.getHeight() > vectorB.getY();
        return (isX && isY);
    }
}

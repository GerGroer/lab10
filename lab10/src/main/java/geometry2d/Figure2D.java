package geometry2d;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

public abstract class Figure2D {
    private double centerX;
    private double centerY;
    private Color color;

    protected Figure2D(double centerX, double centerY, Color color) {
        this.centerX = centerX;
        this.centerY = centerY;
        this.color = color;
    }

    public abstract String getName();

    public abstract double area();

    public abstract double perimeter();

    public abstract double halfWidth();

    public abstract double halfHeight();

    public abstract boolean contains(double x, double y);

    protected abstract void paint(GraphicsContext gc);

    public final void draw(GraphicsContext gc) {
        gc.setFill(color);
        gc.setStroke(color.darker());
        gc.setLineWidth(2);
        paint(gc);
    }

    public void moveTo(double x, double y) {
        this.centerX = x;
        this.centerY = y;
    }

    public double getCenterX() { return centerX; }

    public double getCenterY() { return centerY; }

    public Color getColor() { return color; }

    public void setColor(Color color) { this.color = color; }
}

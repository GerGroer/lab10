package geometry2d;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

public class Triangle extends Figure2D {
    private final double base;
    private final double height;

    public Triangle(double centerX, double centerY, double base, double height, Color color) {
        super(centerX, centerY, color);
        this.base = base;
        this.height = height;
    }

    @Override public String getName() { return "Треугольник"; }
    @Override public double area() { return base * height / 2; }

    @Override
    public double perimeter() {
        return base + 2 * Math.hypot(base / 2, height);
    }

    @Override public double halfWidth() { return base / 2; }
    @Override public double halfHeight() { return height / 2; }

    private double[] xs() {
        return new double[] {getCenterX(), getCenterX() + base / 2, getCenterX() - base / 2};
    }

    private double[] ys() {
        return new double[] {getCenterY() - height / 2, getCenterY() + height / 2, getCenterY() + height / 2};
    }

    @Override
    public boolean contains(double px, double py) {
        double[] x = xs();
        double[] y = ys();
        double d1 = sign(px, py, x[0], y[0], x[1], y[1]);
        double d2 = sign(px, py, x[1], y[1], x[2], y[2]);
        double d3 = sign(px, py, x[2], y[2], x[0], y[0]);
        boolean hasNeg = d1 < 0 || d2 < 0 || d3 < 0;
        boolean hasPos = d1 > 0 || d2 > 0 || d3 > 0;
        return !(hasNeg && hasPos);
    }

    private static double sign(double px, double py, double ax, double ay, double bx, double by) {
        return (px - bx) * (ay - by) - (ax - bx) * (py - by);
    }

    @Override
    protected void paint(GraphicsContext gc) {
        gc.fillPolygon(xs(), ys(), 3);
        gc.strokePolygon(xs(), ys(), 3);
    }
}

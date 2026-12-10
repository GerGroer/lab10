package geometry2d;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

public class Ellipse extends Figure2D {
    private final double radiusX;
    private final double radiusY;

    public Ellipse(double centerX, double centerY, double radiusX, double radiusY, Color color) {
        super(centerX, centerY, color);
        this.radiusX = radiusX;
        this.radiusY = radiusY;
    }

    @Override public String getName() { return "Эллипс"; }
    @Override public double area() { return Math.PI * radiusX * radiusY; }

    @Override
    public double perimeter() {
        double a = radiusX;
        double b = radiusY;
        return Math.PI * (3 * (a + b) - Math.sqrt((3 * a + b) * (a + 3 * b)));
    }

    @Override public double halfWidth() { return radiusX; }
    @Override public double halfHeight() { return radiusY; }

    @Override
    public boolean contains(double x, double y) {
        double dx = (x - getCenterX()) / radiusX;
        double dy = (y - getCenterY()) / radiusY;
        return dx * dx + dy * dy <= 1;
    }

    @Override
    protected void paint(GraphicsContext gc) {
        double x = getCenterX() - radiusX;
        double y = getCenterY() - radiusY;
        gc.fillOval(x, y, 2 * radiusX, 2 * radiusY);
        gc.strokeOval(x, y, 2 * radiusX, 2 * radiusY);
    }
}

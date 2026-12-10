package geometry2d;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

public class Circle extends Figure2D {
    private final double radius;

    public Circle(double centerX, double centerY, double radius, Color color) {
        super(centerX, centerY, color);
        this.radius = radius;
    }

    @Override public String getName() { return "Круг"; }
    @Override public double area() { return Math.PI * radius * radius; }
    @Override public double perimeter() { return 2 * Math.PI * radius; }
    @Override public double halfWidth() { return radius; }
    @Override public double halfHeight() { return radius; }

    @Override
    public boolean contains(double x, double y) {
        double dx = x - getCenterX();
        double dy = y - getCenterY();
        return dx * dx + dy * dy <= radius * radius;
    }

    @Override
    protected void paint(GraphicsContext gc) {
        double x = getCenterX() - radius;
        double y = getCenterY() - radius;
        gc.fillOval(x, y, 2 * radius, 2 * radius);
        gc.strokeOval(x, y, 2 * radius, 2 * radius);
    }
}

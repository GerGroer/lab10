package geometry2d;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

public class Rectangle extends Figure2D {
    private final double width;
    private final double height;

    public Rectangle(double centerX, double centerY, double width, double height, Color color) {
        super(centerX, centerY, color);
        this.width = width;
        this.height = height;
    }

    @Override public String getName() { return "Прямоугольник"; }
    @Override public double area() { return width * height; }
    @Override public double perimeter() { return 2 * (width + height); }
    @Override public double halfWidth() { return width / 2; }
    @Override public double halfHeight() { return height / 2; }

    @Override
    public boolean contains(double x, double y) {
        return Math.abs(x - getCenterX()) <= width / 2 && Math.abs(y - getCenterY()) <= height / 2;
    }

    @Override
    protected void paint(GraphicsContext gc) {
        double x = getCenterX() - width / 2;
        double y = getCenterY() - height / 2;
        gc.fillRect(x, y, width, height);
        gc.strokeRect(x, y, width, height);
    }
}

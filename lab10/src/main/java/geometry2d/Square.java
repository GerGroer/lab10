package geometry2d;

import javafx.scene.paint.Color;

public class Square extends Rectangle {
    public Square(double centerX, double centerY, double side, Color color) {
        super(centerX, centerY, side, side, color);
    }

    @Override public String getName() { return "Квадрат"; }
}

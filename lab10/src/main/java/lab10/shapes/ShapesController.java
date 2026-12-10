package lab10.shapes;

import geometry2d.Circle;
import geometry2d.Ellipse;
import geometry2d.Figure2D;
import geometry2d.Rectangle;
import geometry2d.Square;
import geometry2d.Triangle;
import javafx.fxml.FXML;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.control.Label;
import javafx.scene.input.MouseButton;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class ShapesController {
    private final Random random = new Random();

    private final List<Figure2D> figures = new ArrayList<>();

    private Figure2D dragged;
    private double grabDx;
    private double grabDy;

    @FXML private Pane canvasHolder;
    @FXML private Canvas canvas;
    @FXML private Label statusLabel;

    @FXML
    private void initialize() {
        canvas.widthProperty().bind(canvasHolder.widthProperty());
        canvas.heightProperty().bind(canvasHolder.heightProperty());
        canvas.widthProperty().addListener(o -> onCanvasResized());
        canvas.heightProperty().addListener(o -> onCanvasResized());
        updateStatus();
        redraw();
    }

    // ---------- кнопки ----------

    @FXML private void onAddCircle()    { addFigure(new Circle(0, 0, range(20, 70), randomColor())); }
    @FXML private void onAddEllipse()   { addFigure(new Ellipse(0, 0, range(30, 80), range(20, 60), randomColor())); }
    @FXML private void onAddRectangle() { addFigure(new Rectangle(0, 0, range(50, 160), range(40, 120), randomColor())); }
    @FXML private void onAddSquare()    { addFigure(new Square(0, 0, range(40, 120), randomColor())); }
    @FXML private void onAddTriangle()  { addFigure(new Triangle(0, 0, range(50, 150), range(50, 140), randomColor())); }

    @FXML
    private void onClear() {
        figures.clear();
        dragged = null;
        updateStatus();
        redraw();
    }

    // ---------- мышь ----------

    @FXML
    private void onMousePressed(MouseEvent e) {
        Figure2D hit = findTopAt(e.getX(), e.getY());
        if (hit == null) {
            return;
        }
        if (e.getButton() == MouseButton.PRIMARY) {
            // «берём» фигуру: она уходит на передний план, остальные сохраняют взаимный порядок
            figures.remove(hit);
            figures.add(hit);
            dragged = hit;
            grabDx = hit.getCenterX() - e.getX();
            grabDy = hit.getCenterY() - e.getY();
            redraw();
        } else if (e.getButton() == MouseButton.SECONDARY) {
            hit.setColor(randomColor());
            redraw();
        }
    }

    @FXML
    private void onMouseDragged(MouseEvent e) {
        if (dragged == null || !e.isPrimaryButtonDown()) {
            return;
        }
        double x = clamp(e.getX() + grabDx, 0, canvas.getWidth());
        double y = clamp(e.getY() + grabDy, 0, canvas.getHeight());
        dragged.moveTo(x, y);
        redraw();
    }

    @FXML
    private void onMouseReleased(MouseEvent e) {
        if (e.getButton() == MouseButton.PRIMARY) {
            dragged = null;
        }
    }

    // ---------- внутреннее ----------

    private void addFigure(Figure2D figure) {
        double w = canvas.getWidth();
        double h = canvas.getHeight();
        double minX = figure.halfWidth();
        double minY = figure.halfHeight();
        double maxX = Math.max(minX, w - figure.halfWidth());
        double maxY = Math.max(minY, h - figure.halfHeight());
        figure.moveTo(range(minX, maxX), range(minY, maxY));
        figures.add(figure);
        updateStatus();
        redraw();
    }

    private Figure2D findTopAt(double x, double y) {
        for (int i = figures.size() - 1; i >= 0; i--) {
            if (figures.get(i).contains(x, y)) {
                return figures.get(i);
            }
        }
        return null;
    }

    /** При уменьшении окна фигуры не должны «потеряться» за границей холста. */
    private void onCanvasResized() {
        double w = canvas.getWidth();
        double h = canvas.getHeight();
        for (Figure2D f : figures) {
            f.moveTo(clamp(f.getCenterX(), 0, w), clamp(f.getCenterY(), 0, h));
        }
        redraw();
    }

    private void redraw() {
        GraphicsContext gc = canvas.getGraphicsContext2D();
        double w = canvas.getWidth();
        double h = canvas.getHeight();
        gc.setFill(Color.WHITE);
        gc.fillRect(0, 0, w, h);
        for (Figure2D f : figures) {
            f.draw(gc);
        }
        gc.setStroke(Color.web("#90a4ae"));
        gc.setLineWidth(1);
        gc.strokeRect(0.5, 0.5, Math.max(0, w - 1), Math.max(0, h - 1));
    }

    private void updateStatus() {
        statusLabel.setText("Фигур на холсте: " + figures.size()
                + ".  ЛКМ — перетащить, ПКМ — сменить цвет.");
    }

    private double range(double min, double max) {
        return min + random.nextDouble() * (max - min);
    }

    private Color randomColor() {
        return Color.hsb(random.nextDouble() * 360, range(0.55, 1.0), range(0.7, 1.0));
    }

    private static double clamp(double v, double min, double max) {
        return Math.max(min, Math.min(max, v));
    }
}

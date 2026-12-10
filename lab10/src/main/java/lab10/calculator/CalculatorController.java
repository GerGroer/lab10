package lab10.calculator;

import javafx.css.PseudoClass;
import javafx.fxml.FXML;
import javafx.event.ActionEvent;
import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.input.KeyEvent;
import javafx.scene.layout.VBox;

public class CalculatorController {
    private static final PseudoClass ERROR = PseudoClass.getPseudoClass("error");

    private final CalculatorModel model = new CalculatorModel();

    @FXML private VBox root;
    @FXML private Label expressionLabel;
    @FXML private Label displayLabel;

    @FXML
    private void initialize() {
        root.sceneProperty().addListener((obs, oldScene, scene) -> {
            if (scene != null) {
                for (Node n : root.lookupAll(".button")) {
                    n.setFocusTraversable(false);
                }
                scene.addEventFilter(KeyEvent.KEY_TYPED, this::onKeyTyped);
                scene.addEventFilter(KeyEvent.KEY_PRESSED, this::onKeyPressed);
            }
        });
        refresh();
    }

    @FXML private void onDigit(ActionEvent e)    { model.digit(text(e).charAt(0)); refresh(); }
    @FXML private void onDot()                   { model.dot(); refresh(); }
    @FXML private void onOperator(ActionEvent e) { model.operator(Operation.fromSymbol(text(e))); refresh(); }
    @FXML private void onEquals()                { model.equalsPressed(); refresh(); }
    @FXML private void onClear()                 { model.clear(); refresh(); }
    @FXML private void onBackspace()             { model.backspace(); refresh(); }
    @FXML private void onSign()                  { model.toggleSign(); refresh(); }

    private static String text(ActionEvent e) {
        return ((Button) e.getSource()).getText();
    }


    private void onKeyTyped(KeyEvent e) {
        String ch = e.getCharacter();
        if (ch.length() != 1) {
            return;
        }
        char c = ch.charAt(0);
        boolean handled = true;
        if (c >= '0' && c <= '9') {
            model.digit(c);
        } else {
            switch (c) {
                case '.', ',' -> model.dot();
                case '+' -> model.operator(Operation.ADD);
                case '-' -> model.minusKey();
                case '*', 'x', 'X', '×' -> model.operator(Operation.MULTIPLY);
                case '/', ':', '÷' -> model.operator(Operation.DIVIDE);
                case '=' -> model.equalsPressed();
                default -> handled = false;
            }
        }
        if (handled) {
            refresh();
        }
        e.consume();
    }

    private void onKeyPressed(KeyEvent e) {
        switch (e.getCode()) {
            case ENTER -> model.equalsPressed();
            case BACK_SPACE -> model.backspace();
            case ESCAPE, DELETE -> model.clear();
            default -> {
                return;
            }
        }
        refresh();
        e.consume();
    }


    private void refresh() {
        String text = model.getDisplay();
        displayLabel.setText(text);
        expressionLabel.setText(model.getExpression());
        displayLabel.pseudoClassStateChanged(ERROR, model.isError());
        int size = text.length() > 18 ? 18 : text.length() > 14 ? 22 : text.length() > 10 ? 28 : 34;
        displayLabel.setStyle("-fx-font-size: " + size + "px;");
    }
}

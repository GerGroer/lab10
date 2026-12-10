package lab10.calculator;

import java.math.BigDecimal;
import java.math.MathContext;

public enum Operation {
    ADD("+"), SUBTRACT("−"), MULTIPLY("×"), DIVIDE("÷");

    private final String symbol;

    Operation(String symbol) {
        this.symbol = symbol;
    }

    public String symbol() {
        return symbol;
    }

    public static Operation fromSymbol(String text) {
        return switch (text) {
            case "+" -> ADD;
            case "-", "−" -> SUBTRACT;
            case "*", "×", "x", "X" -> MULTIPLY;
            case "/", "÷", ":" -> DIVIDE;
            default -> throw new IllegalArgumentException("Неизвестная операция: " + text);
        };
    }

    public BigDecimal apply(BigDecimal left, BigDecimal right) {
        return switch (this) {
            case ADD -> left.add(right);
            case SUBTRACT -> left.subtract(right);
            case MULTIPLY -> left.multiply(right);
            case DIVIDE -> {
                if (right.signum() == 0) {
                    throw new ArithmeticException("Деление на ноль");
                }
                yield left.divide(right, MathContext.DECIMAL64);
            }
        };
    }
}

package lab10.calculator;

import java.math.BigDecimal;
import java.math.MathContext;

public class CalculatorModel {
    public static final int MAX_DIGITS = 15;
    public static final String DIVISION_BY_ZERO_MESSAGE = "Ошибка: деление на 0";

    private static final MathContext MC = MathContext.DECIMAL64;

    private String entry = "0";
    private BigDecimal accumulator;
    private Operation pending;
    private boolean newEntry = true;
    private boolean fresh = true;
    private boolean error;


    public void digit(char d) {
        if (d < '0' || d > '9') {
            return;
        }
        if (error) {
            clear();
        }
        if (newEntry) {
            startEntry(String.valueOf(d));
        } else if (entry.equals("0") || entry.equals("-0")) {
            entry = entry.substring(0, entry.length() - 1) + d;
        } else if (digitCount() < MAX_DIGITS) {
            entry += d;
        }
    }

    public void dot() {
        if (error) {
            clear();
        }
        if (newEntry) {
            startEntry("0.");
        } else if (!entry.contains(".") && digitCount() < MAX_DIGITS) {
            entry += ".";
        }
    }

    public void toggleSign() {
        if (error) {
            clear();
        }
        if (newEntry && (pending != null || fresh)) {
            startEntry("-0");
        } else if (newEntry) {
            entry = format(parse(entry).negate());
        } else {
            entry = entry.startsWith("-") ? entry.substring(1) : "-" + entry;
        }
    }


    public void minusKey() {
        if (!error && newEntry && (pending != null || fresh)) {
            toggleSign();
        } else {
            operator(Operation.SUBTRACT);
        }
    }

    public void operator(Operation op) {
        if (error) {
            return;
        }
        if (pending != null && newEntry) {
            pending = op;
            return;
        }
        BigDecimal current = parse(entry);
        if (pending != null) {
            try {
                accumulator = pending.apply(accumulator, current).round(MC);
            } catch (ArithmeticException ex) {
                fail();
                return;
            }
        } else {
            accumulator = current;
        }
        pending = op;
        entry = format(accumulator);
        newEntry = true;
        fresh = false;
    }

    public void equalsPressed() {
        if (error) {
            return;
        }
        BigDecimal result;
        if (pending == null) {
            result = parse(entry);
        } else if (newEntry) {
            result = accumulator;
        } else {
            try {
                result = pending.apply(accumulator, parse(entry)).round(MC);
            } catch (ArithmeticException ex) {
                fail();
                return;
            }
        }
        entry = format(result);
        pending = null;
        accumulator = null;
        newEntry = true;
        fresh = false;
    }

    public void backspace() {
        if (error) {
            clear();
            return;
        }
        if (newEntry) {
            return;
        }
        entry = entry.substring(0, entry.length() - 1);
        if (entry.isEmpty() || entry.equals("-")) {
            entry = "0";
        }
    }

    public void clear() {
        entry = "0";
        accumulator = null;
        pending = null;
        newEntry = true;
        fresh = true;
        error = false;
    }



    public String getDisplay() {
        return error ? DIVISION_BY_ZERO_MESSAGE : entry;
    }

    public String getExpression() {
        return pending != null ? format(accumulator) + " " + pending.symbol() : "";
    }

    public boolean isError() {
        return error;
    }



    private void startEntry(String text) {
        entry = text;
        newEntry = false;
        fresh = false;
    }

    private void fail() {
        clear();
        error = true;
    }

    private int digitCount() {
        int n = 0;
        for (char c : entry.toCharArray()) {
            if (c >= '0' && c <= '9') {
                n++;
            }
        }
        return n;
    }

    private static BigDecimal parse(String s) {
        return new BigDecimal(s);
    }

    static String format(BigDecimal value) {
        BigDecimal r = value.round(MC).stripTrailingZeros();
        String plain = r.toPlainString();
        if (plain.length() <= 20) {
            return plain;
        }
        return r.round(new MathContext(10)).stripTrailingZeros().toString();
    }
}

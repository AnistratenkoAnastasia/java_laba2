package com.example;

/**
 * Калькулятор для вычисления арифметических выражений в строковом формате.
 * <p>
 * Поддерживает операции {@code +}, {@code -}, {@code *}, {@code /}, скобки и унарный минус.
 * Все пробелы игнорируются. При ошибках ввода выбрасывает {@code IllegalArgumentException}.
 * </p>
 */
public class Calculator {

    /**
     * Вычисляет значение математического выражения.
     *
     * @param expression строка с выражением
     * @return результат вычисления
     * @throws IllegalArgumentException если выражение пустое, содержит недопустимые символы,
     *         нарушены скобки или происходит деление на ноль
     */
    public double execute(String expression) {
        if (expression == null || expression.trim().isEmpty()) {
            throw new IllegalArgumentException("Ошибка: пустое выражение");
        }

        expression = expression.replaceAll("\\s+", "");

        try {
            return evaluate(expression);
        } catch (Exception e) {
            throw new IllegalArgumentException("Ошибка: некорректное выражение");
        }
    }

    /**
     * Основной метод разбора и вычисления выражения.
     * Использует два стека: для значений и операторов.
     *
     * @param expression выражение без пробелов
     * @return вычисленное значение
     */
    private double evaluate(String expression) {
        java.util.Stack<Double> values = new java.util.Stack<>();
        java.util.Stack<Character> ops = new java.util.Stack<>();

        String number = "";
        for (int i = 0; i < expression.length(); i++) {
            char c = expression.charAt(i);
            if (Character.isDigit(c) || c == '.')
                number += c;
            else {
                pushNumberIfNotEmpty(values, number);
                number = "";

                switch (c) {
                case '(' -> ops.push(c);
                case ')' -> {
                    while (!ops.isEmpty() && ops.peek() != '(') {
                        char op = ops.peek();
                        ops.pop();
                        applyOp(values, op);
                    }

                    if (ops.isEmpty())
                        throw new IllegalArgumentException("Ошибка: нет открывающей скобки");
                    ops.pop();
                    }
                case '+', '-', '*', '/' -> {
                    if (c == '-' && (i == 0 || expression.charAt(i - 1) == '(')) {
                        number = "-";
                        continue;
                    }

                    while (!ops.isEmpty() && precedence(ops.peek()) >= precedence(c)) {
                        char op = ops.peek();
                        ops.pop();
                        applyOp(values, op);
                    }
                    ops.push(c);
                    }
                default -> throw new IllegalArgumentException("Ошибка: недопустимый символ '" + c + "'");
                }
            }
        }

        pushNumberIfNotEmpty(values, number);

        while (!ops.isEmpty()) {
            char op = ops.peek();
            ops.pop();
            if (op == '(')
                throw new IllegalArgumentException("Ошибка: нет закрывающей скобки");
            applyOp(values, op);
        }

        if (values.isEmpty())
            throw new IllegalArgumentException("Ошибка: пустое выражение");
        
        double result = values.peek();
        values.pop();
        return result;
    }

    /**
     * Преобразует строку в число и добавляет в стек, если строка не пустая.
     *
     * @param values стек значений
     * @param number строковое представление числа
     * @throws IllegalArgumentException если строка равна {@code "."} или {@code "-"}
     */
    private void pushNumberIfNotEmpty(java.util.Stack<Double> values, String number) {
        if (!number.isEmpty()) {
            if (number.equals(".") || number.equals("-"))
                throw new IllegalArgumentException("Ошибка: некорректное число");
            values.push(Double.valueOf(number));
        }
    }

    /**
     * Возвращает приоритет оператора.
     * {@code +} и {@code -} — 1, {@code *} и {@code /} — 2, остальное — 0.
     *
     * @param op символ оператора
     * @return числовой приоритет
     */
    private int precedence(char op) {
        if (op == '+' || op == '-') return 1;
        if (op == '*' || op == '/') return 2;
        return 0;
    }

    /**
     * Извлекает два операнда из стека, применяет оператор и помещает результат обратно.
     *
     * @param values стек значений
     * @param op оператор
     * @throws IllegalArgumentException если операндов недостаточно или оператор неизвестен
     */
    private void applyOp(java.util.Stack<Double> values, char op) {
        if (values.isEmpty())
            throw new IllegalArgumentException("Ошибка: недостаточно операндов");
        double b = values.peek(); 
        values.pop();

        if (values.isEmpty())
            throw new IllegalArgumentException("Ошибка: недостаточно операндов");
        double a = values.peek(); 
        values.pop();

        switch (op) {
            case '+' -> values.push(a + b);
            case '-' -> values.push(a - b);
            case '*' -> values.push(a * b);
            case '/' -> {
                if (b == 0)
                    throw new IllegalArgumentException("Ошибка: деление на ноль");
                values.push(a / b);
            }
            default -> throw new IllegalArgumentException("Ошибка: неизвестный оператор");
        }
    }
}
package com.example;

public class Calculator {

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

    private double evaluate(String expression) {
        Stack<Double> values = new Stack<>();
        Stack<Character> ops = new Stack<>();

        String number = "";
        for (int i = 0; i < expression.length(); i++) {
            char c = expression.charAt(i);
            if (Character.isDigit(c) || c == '.')
                number += c;
            else {
                pushNumberIfNotEmpty(values, number);
                number = "";

                switch (c) {
                case '(':
                    ops.push(c);
                    break;
                case ')':
                    while (!ops.isEmpty() && ops.peek() != '(') {
                    char op = ops.peek();
                    ops.pop();
                    applyOp(values, op);
                    }

                    if (ops.isEmpty())
                        throw new IllegalArgumentException("Ошибка: нет открывающей скобки");
                    ops.pop();
                    break;
                case '+':
                case '-':
                case '*':
                case '/':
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
                    break;
                default:
                    throw new IllegalArgumentException("Ошибка: недопустимый символ '" + c + "'");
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

    private void pushNumberIfNotEmpty(Stack<Double> values, String number) {
        if (!number.isEmpty()) {
            if (number.equals(".") || number.equals("-"))
                throw new IllegalArgumentException("Ошибка: некорректное число");
            values.push(Double.valueOf(number));
        }
    }

    private int precedence(char op) {
        if (op == '+' || op == '-') return 1;
        if (op == '*' || op == '/') return 2;
        return 0;
    }

    private void applyOp(Stack<Double> values, char op) {
        if (values.isEmpty())
            throw new IllegalArgumentException("Ошибка: недостаточно операндов");
        double b = values.peek(); 
        values.pop();

        if (values.isEmpty())
            throw new IllegalArgumentException("Ошибка: недостаточно операндов");
        double a = values.peek(); 
        values.pop();

        switch (op) {
            case '+': values.push(a + b); break;
            case '-': values.push(a - b); break;
            case '*': values.push(a * b); break;
            case '/':
                if (b == 0)
                    throw new IllegalArgumentException("Ошибка: деление на ноль");
                values.push(a / b);
                break;
            default:
                throw new IllegalArgumentException("Ошибка: неизвестный оператор");
        }
    }
}
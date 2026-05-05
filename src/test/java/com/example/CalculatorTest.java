package com.example;

import static org.junit.Assert.assertEquals;
import org.junit.Test;

public class CalculatorTest {

    private final Calculator calculator = new Calculator();

    // обычные операции
    @Test
    public void testAddition() {
        assertEquals(5.0, calculator.execute("2+3"), 1e-9);
    }

    @Test
    public void testSubtraction() {
        assertEquals(6.0, calculator.execute("10-4"), 1e-9);
    }

    @Test
    public void testMultiplication() {
        assertEquals(15.0, calculator.execute("3*5"), 1e-9);
    }

    @Test
    public void testDivision() {
        assertEquals(5.0, calculator.execute("10/2"), 1e-9);
    }

    @Test
    public void testDecimalNumbers() {
        assertEquals(4.0, calculator.execute("1.5+2.5"), 1e-9);
        assertEquals(6.28, calculator.execute("3.14*2"), 1e-9);
        assertEquals(0.5, calculator.execute("1/2.0"), 1e-9);
    }

    // операции с разным приоритетом
    @Test
    public void testOperatorPrecedence() {
        // * и / выполняются раньше + и -
        assertEquals(14.0, calculator.execute("2+3*4"), 1e-9);
        assertEquals(4.0, calculator.execute("10-2*3"), 1e-9);
        assertEquals(7.0, calculator.execute("1+2*3-0"), 1e-9);
    }

    // выражения со скобками
    @Test
    public void testParentheses() {
        assertEquals(20.0, calculator.execute("(2+3)*4"), 1e-9);
        assertEquals(2.0, calculator.execute("10/(2+3)"), 1e-9);
        assertEquals(6.0, calculator.execute("((1+2)*2)"), 1e-9);
    }

    @Test
    public void testNestedParentheses() {
        assertEquals(13.0, calculator.execute("((1+2)*3)+4"), 1e-9);
        assertEquals(-5.0, calculator.execute("(2-(3+4))*1"), 1e-9);
    }

    @Test
    public void testUnaryMinus() {
        // минус в начале выражения
        assertEquals(-2.0, calculator.execute("-5+3"), 1e-9);
        // минус сразу после открывающей скобки
        assertEquals(-6.0, calculator.execute("(-2)*3"), 1e-9);
    }

    // с пробелами
    @Test
    public void testWhitespaceHandling() {
        assertEquals(7.0, calculator.execute(" 3 + 4 "), 1e-9);
        assertEquals(10.0, calculator.execute("  2  *  5  "), 1e-9);
    }

    // обработка ошибок
    @Test(expected = IllegalArgumentException.class)
    public void testNullInput() {
        calculator.execute(null);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testEmptyInput() {
        calculator.execute("");
    }

    @Test(expected = IllegalArgumentException.class)
    public void testWhitespaceOnlyInput() {
        calculator.execute("   ");
    }

    @Test(expected = IllegalArgumentException.class)
    public void testDivisionByZero() {
        calculator.execute("5/0");
    }

    @Test(expected = IllegalArgumentException.class)
    public void testUnbalancedParenthesesOpen() {
        calculator.execute("(2+3");
    }

    @Test(expected = IllegalArgumentException.class)
    public void testUnbalancedParenthesesClose() {
        calculator.execute("2+3)");
    }

    @Test(expected = IllegalArgumentException.class)
    public void testInvalidCharacter() {
        calculator.execute("2&3");
    }

    @Test(expected = IllegalArgumentException.class)
    public void testInvalidNumberFormat() {
        calculator.execute("2.3.4");
    }
}
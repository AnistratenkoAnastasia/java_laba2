package com.example;

import java.util.Scanner;

/**
 * Консольное приложение-калькулятор.
 * <p>
 * Предоставляет пользователю меню для ввода арифметических выражений
 * и вывода результатов вычислений. Поддерживает целые и дробные числа.
 * </p>
 */
public class App {
    
    /**
     * Точка входа в приложение.
     * <p>
     * Запускает интерактивный режим: выводит меню, принимает выражения от пользователя,
     * вычисляет результаты и обрабатывает ошибки ввода.
     * Целые результаты выводятся без десятичной части.
     * </p>
     *
     * @param args аргументы командной строки (не используются)
     */
    public static void main( String[] args )
    {
        Scanner scanner = new Scanner(System.in);
        Calculator calculator = new Calculator();

        System.out.println("0. Exit");
        System.out.println("1. Start");

        int a = scanner.nextInt();
        scanner.nextLine();

        while (a != 0) {
            System.out.print("Enter arithmetic expression: ");
            String input = scanner.nextLine().trim();

            try {
                double result = calculator.execute(input);
                
                if (result == (long) result) {
                    System.out.println("Result: " + (long) result);
                } else {
                    System.out.println("Result: " + result);
                }
            } catch (IllegalArgumentException e) {
                System.err.println("ERROR! " + e.getMessage());
            }


            System.out.println("0. Exit");
            System.out.println("1. Start");
            a = scanner.nextInt();
        }

        scanner.close();
    }
}
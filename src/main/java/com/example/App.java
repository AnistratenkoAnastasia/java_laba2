package com.example;

import java.util.Scanner;

public class App {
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

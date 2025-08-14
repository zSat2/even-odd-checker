package com.example;

import java.util.Scanner;

/**
 * A simple console application that checks whether a user-input number is even or odd.
 */
public class EvenOddChecker {
    
    /**
     * Main method that runs the even/odd checker application.
     * @param args command line arguments (not used)
     */
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("=== Even/Odd Number Checker ===");
        System.out.println("This application checks if a number is even or odd.");
        System.out.println();
        
        try {
            System.out.print("Please enter an integer: ");
            
            // Check if input is available
            if (scanner.hasNextInt()) {
                int number = scanner.nextInt();
                
                // Check if the number is even or odd
                if (isEven(number)) {
                    System.out.println(number + " is an EVEN number.");
                } else {
                    System.out.println(number + " is an ODD number.");
                }
            } else {
                System.out.println("Error: Please enter a valid integer.");
            }
            
        } catch (Exception e) {
            System.out.println("Error: An unexpected error occurred. Please try again.");
        } finally {
            scanner.close();
        }
        
        System.out.println();
        System.out.println("Thank you for using the Even/Odd Number Checker!");
    }
    
    /**
     * Checks if a given number is even.
     * @param number the number to check
     * @return true if the number is even, false if odd
     */
    public static boolean isEven(int number) {
        return number % 2 == 0;
    }
} 
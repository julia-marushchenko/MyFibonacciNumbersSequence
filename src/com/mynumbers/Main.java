/**
 *  Java program to demonstrate Fibonacci numbers recursively.
 */

package com.mynumbers;

import java.util.ArrayList;
import java.util.List;

/**
 *  Main class.
 */
public class Main {

    // Method to return a number of a Fibonacci sequence.
    public static int printFibonacci(int number){

        // Condition.
        if(number <= 1) {
            return number;
        }

        // Return Statement.
        return printFibonacci(number - 1) + printFibonacci(number - 2);
    }

    // Main method to run java program
    public static void main(String[] args) {

        // How many numbers are to be displayed.
        int number = 11;

        // Calling method printFibonacci
        for (int i = number; i >= 0; i--) {
            System.out.print(printFibonacci(i) + " "); // Output: 89 55 34 21 13 8 5 3 2 1 1 0
        }

    }

}
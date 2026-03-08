package com.smu.mscda;

import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("=== String Processor ===");
        System.out.print("Please enter a lower-case string: ");
        
        String input = scanner.nextLine();
        
        if (input == null || input.trim().isEmpty()) {
            System.out.println("Input cannot be empty. Exiting.");
            scanner.close();
            return;
        }

        String capitalized = StringProcessor.capitalizeString(input);
        String md5Hex = StringProcessor.generateMd5Hex(input);

        System.out.println("\n--- Results ---");
        System.out.println("Original Input : " + input);
        System.out.println("Capitalized    : " + capitalized);
        System.out.println("MD5 Hex        : " + md5Hex);
        
        scanner.close();
    }
}

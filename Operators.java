/**
 * JavaBasicsDemo.java
 * * A simple program demonstrating:
 * 1. Data Types (Primitive and Reference)
 * 2. Operators (Arithmetic, Relational, Logical)
 * 3. Methods (Static, Instance, Return types)
 */

public class Operators {
    public static void main(String[] args) {
        System.out.println("=== JAVA BASICS DEMO ===\n");

        // --- 2. Data Types ---
        System.out.println("--- Data Types ---");
        
        // Primitive Types
        int age = 25;                  // Integer (whole number)
        double price = 19.99;          // Floating point number
        char grade = 'A';              // Single character
        boolean isJavaFun = true;      // True/False
        
        // Reference Types (Objects)
        String name = "Gemini";        // String is a class, not a primitive
        int[] numbers = {1, 2, 3};     // Arrays are objects

        System.out.println("Integer: " + age);
        System.out.println("Double: " + price);
        System.out.println("Char: " + grade);
        System.out.println("Boolean: " + isJavaFun);
        System.out.println("String: " + name);
        System.out.println();

        // --- 3. Operators ---
        System.out.println("--- Operators ---");

        // Arithmetic Operators (+, -, *, /, %)
        int sum = 10 + 5;
        int remainder = 10 % 3; // Modulus (remainder of division)
        System.out.println("10 + 5 = " + sum);
        System.out.println("10 % 3 = " + remainder);

        // Relational Operators (>, <, ==, !=)
        boolean isAdult = age >= 18;
        System.out.println("Is age >= 18? " + isAdult);

        // Logical Operators (&&, ||, !)
        boolean hasLicense = true;
        boolean canDrive = isAdult && hasLicense; // AND operator
        System.out.println("Can drive (Adult AND License)? " + canDrive);
        System.out.println();

        // --- 4. Methods ---
        System.out.println("--- Methods ---");

        // Calling a Static Method with Return Value
        int squared = squareNumber(5);
        System.out.println("Square of 5 is: " + squared);
    }

    // --- Method Definitions ---
    // B. Static Method (returns an int)
    public static int squareNumber(int num) {
        return num * num;
    }
}
package collections.com;

import java.util.ArrayList;

public class ArrayLint {
    public static void main(String[] args) {

        // Create an ArrayList of Integers
        ArrayList<Integer> numbers = new ArrayList<>();

        // Add 10 numbers
        for (int i = 1; i <= 10; i++) {
            numbers.add(i * 10);  // adding multiples of 10 (10, 20, 30, ...)
        }

        // Print using for-each loop
        System.out.println("Numbers in ArrayList:");
        for (int num : numbers) {
            System.out.println(num);
        }
    }
}

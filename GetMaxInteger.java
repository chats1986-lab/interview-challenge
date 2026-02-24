/**
 * Returns the maximum value in the given integer array.
 *
 * @param arr the input array (must not be null or empty)
 * @return the maximum integer in the array
 * @throws IllegalArgumentException if array is null or empty
 */

import java.util.Scanner;

public class GetMaxInteger {

    public static int findMaximum(int[] arr) {

        // Validation Check
        if(arr == null || arr.length == 0){
            throw new IllegalArgumentException("Array must not be null or empty");
        }

        // Initialize max with first element
        int max = arr[0];

        // Iterate through the array to find the maximum
        for (int i = 1; i < arr.length; i++) {
            if(arr[i] > max){
                max = arr[i];
            }
        }

        return max;

    }

    public static void main(String[] args){
        // Create Scanner for reading user input from console
        Scanner scanner = new Scanner(System.in);

        try {
            System.out.print("Enter number of elements: ");
            int n = scanner.nextInt();
            int[] arr = new int[n]; // A primitive, fixed-size array so it can't be initialized before like dynamic Array list
        
            // Collect list of integrers from user
            System.out.println("Enter array elements: ");
            for (int i = 0; i < n; i++) {
                arr[i] = scanner.nextInt();
            }

            // Store and Display the max number
            int max = findMaximum(arr);
            System.out.println("Maximum value: " + max);

        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        } catch (Exception e) {
            // Catch any other unexpected exceptions
            System.out.println("Unexpected error: " + e.getMessage());
        } finally {
            // Ensures Close scanner to release system resources
            scanner.close();
        }
    }
    
}


/*
Example iteration:
Input: [3, 7, 2, 9, 5]

Step-by-step:
Initial max = 3
i=1: 7 > 3 → max = 7
i=2: 2 ≤ 7 → max unchanged
i=3: 9 > 7 → max = 9
i=4: 5 ≤ 9 → max unchanged

Final max = 9

Time Complexity => O(n) one pass through input
Space Complexity => O(1) only a single variable 'max' is used
*/
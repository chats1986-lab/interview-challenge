/**
 * Removes duplicate values from an ArrayList in-place.
 *
 * @param list ArrayList of strings to remove duplicates from
 * @throws IllegalArgumentException if list is null
 */

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Scanner;

public class RemoveDuplicates {
    public static void removeDuplicates(ArrayList<String> list){

        // Validation check
        if(list == null){
            throw new IllegalArgumentException("Input list must not be null");
        }

        HashSet<String> seen = new HashSet<>();
        int writeIndex = 0;
        int size = list.size();


        // Iterate through the list and overwrite positions with unique values using two pointer method;
        for(int readIndex = 0; readIndex < size; readIndex++){
            String current = list.get(readIndex);

            if(!seen.contains(current)){
                seen.add(current);
                list.set(writeIndex++, current);
            }
        }

        // Remove trailing duplicates
        for(int i= size - 1; i >= writeIndex; i--){
            list.remove(i);
        }

    }

    public static void main(String[] args){

        // Create Scanner for reading user input from console
        Scanner scanner = new Scanner(System.in);

        try {
            // Initialize dynamic list to store user-provided strings
            ArrayList<String> list = new ArrayList<>();

            // Read number of elements to be inserted into the list
            System.out.print("Enter number of elements: ");
            int n = scanner.nextInt();
            scanner.nextLine(); 

            // Collect list elements from user
            System.out.print("Enter elements: ");
            for(int i = 0; i < n; i++){
                list.add(scanner.nextLine());
            }

            // Invoke the two-pointer removal method defined above
            removeDuplicates(list);

            // Display updated list
            System.out.println("List after removing duplicates: " + list);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Unexpected error: " + e.getMessage());
        } finally {
            // Ensures Close scanner to release system resources
            scanner.close();
        }
    }
}

/* 
Example of iteration: 

Initial: [apple, banana, apple, orange, banana]

Iteration 1: readIndex=0 ("apple") → not in seen → write at index 0 => ["apple", "banana", "apple", "orange", "banana"]
Iteration 2: readIndex=1 ("banana") → not in seen → write at index 1 => ["apple", "banana", "apple", "orange", "banana"]
Iteration 3: readIndex=2 ("apple") → already in seen → skip
Iteration 4: readIndex=3 ("orange") → not in seen → write at index 2 => ["apple", "banana", "orange", "orange", "banana"]
Iteration 5: readIndex=4 ("banana") → already in seen → skip

Index:   0       1       2       3       4
List: [apple, banana, orange, orange, banana]
writeIndex = 3; size = 5;

Iteration 1: i = 4 => remove → ["apple", "banana", "orange", "orange"]
Iteration 2: i = 3 => remove → ["apple", "banana", "orange"]

Final list after trimming: ["apple", "banana", "orange"]

Time Complexity => O(n) one pass through input
Space Complexity => O(n) HashSet stores unique values
*/
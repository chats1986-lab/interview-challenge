/**
 * Remove all occurrences of a given value from an ArrayList<String> in-place.
 * @param list: ["apple", "banana", "apple", "orange", "apple", "grape"]
 * @param ValueToBeRemoved: "apple"
 * @throws IllegalArgumentException if array is null or empty
 */

import java.util.ArrayList;
import java.util.Objects;
import java.util.Scanner;

public class RemoveFromArrayList {

    public static void removeAllOccurrences(ArrayList<String> list, String value){

        // Validation Check
        if(list == null){
            throw new IllegalArgumentException("List must not be null");
        }

        int writeIndex = 0;
        int size = list.size();

        // Two-pointer approach: readIndex scans all elements,
        // writeIndex overwrites positions with elements to retain 
        for(int readIndex = 0; readIndex < size; readIndex++){
            String current = list.get(readIndex);

            // Retains non-matching elements using write pointer to avoid repeated shifting
            if(!Objects.equals(current, value)){
                list.set(writeIndex++, current);
            }
        }

        // This ensures to remove all trailing elements
        for(int i = size -1; i >= writeIndex; i--){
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

            // Read the value that should be removed from the list
            System.out.print("Enter value to remove: ");
            String value = scanner.nextLine();

            // Invoke the two-pointer removal method defined above
            removeAllOccurrences(list, value);

            // Display the updated list after removal
            System.out.println("Updated list: " + list);
        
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

Initial: [apple, banana, apple, orange], value = "apple"
Iteration 1: readIndex=0 (apple) → skip
Iteration 2: readIndex=1 (banana) → write at index 0 => [banana, banana, apple, orange]
Iteration 3: readIndex=2 (apple) → skip
Iteration 4: readIndex=3 (orange) → write at index 1 => [banana, orange, apple, orange]

Index:   0       1       2      3
List: [banana, orange, apple, orange]
witeIndex = 2;
size = 4;
Iteration 1: i = 3 => [banana, orange, apple]
Iteration 2: i = 2 => [banana, orange]
Final list after trimming: [banana, orange]

Time Complexity => O(n) one pass through input
Space Complexity => O(1) only a few integer and reference variables used, no extra list/array
*/
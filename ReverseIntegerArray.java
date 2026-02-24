/**
 * Reverses an integer array in-place.
 *
 * @param arr integer array to be reversed
 * @throws IllegalArgumentException if array is null
 */

public class ReverseIntegerArray {
    public static void reverse(int[] arr){
        // Validation check
        if (arr == null || arr.length == 0) {
            throw new IllegalArgumentException("Array must not be null");
        }

        int left = 0;
        int right = arr.length - 1;

        while (left < right) {
            // Swap arr[left] and arr[right]
            int temp = arr[left];
            arr[left] = arr[right];
            arr[right] = temp;

            left++;
            right--;
        }
    }

    public static void main(String [] args){
        try {
            int[] arr = {1,2,3,4,5};
            reverse(arr);

            System.out.print("Reversed array: ");
            for(int num : arr){
                System.out.print(num + " ");
            }
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Unexpected error: " + e.getMessage());
        }
    }
}

/*
Example iteration:
Input: [1, 2, 3, 4, 5]

Step-by-step:
Iteration 1: Swap 1 and 5 → [5, 2, 3, 4, 1]
left = 1, right = 3

Iteration 2: Swap 2 and 4 → [5, 4, 3, 2, 1]
left = 2, right = 2


Final Output:
[5, 4, 3, 2, 1]

Time Complexity => O(n) one pass through only through half of the array
Space Complexity => O(1) Only a temporary variable used for swapping.
*/
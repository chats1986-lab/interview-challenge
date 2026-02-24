 /**
 * Returns the second largest element from an integer array.
 *
 * @param arr input integer array
 * @return second largest integer
 * @throws IllegalArgumentException if array is null, empty, or has less than 2 distinct elements
 */



public class GetSecondMaxInteger {

    public static int findSecondMaximum(int [] arr){

        // Validation Check 
        if (arr == null || arr.length < 2) {
            throw new IllegalArgumentException("Array must have at least 2 elements");
        }


        Integer largest = null;
        Integer secondLargest = null;

        // Iterate through the list and update largest and secondLargest elements
        for(int num : arr){
            if(largest == null || num > largest){
                secondLargest = largest;
                largest = num;
            }else if(num < largest && (secondLargest == null || num > secondLargest)){
                secondLargest = num;
            }
        }

        // Distinct elements check 
        if(secondLargest == null){
            throw new IllegalArgumentException("Array must have at least 2 distinct elements");
        }

        return secondLargest;

    }


    public static void main(String[] args){
        try {
            int [] arr = {1, 2, 3, 4, 4, 5};
            int secondMax = findSecondMaximum(arr);
            System.out.println("Second largest element is: " + secondMax);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Unexpected error: " + e.getMessage());
        }
    }
}

/*
Example iteration:
Input: [1, 2, 3, 4, 4, 5]

Initialize:
largest = null
secondLargest = null

Iteration 1: 1 → largest = 1, secondLargest = null
Iteration 2: 2 → 2 > 1 → secondLargest = 1, largest = 2
Iteration 3: 3 → 3 > 2 → secondLargest = 2, largest = 3
Iteration 4: 4 → 4 > 3 → secondLargest = 3, largest = 4
Iteration 5: 4 → 4 == largest → skip
Iteration 6: 5 → 5 > 4 → secondLargest = 4, largest = 5

Result: 4

Time Complexity => O(n) one pass through input
Space Complexity => O(1) Only two variables largest and secondLargest used
*/
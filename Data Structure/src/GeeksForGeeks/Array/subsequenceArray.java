package GeeksForGeeks.Array;

import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

public class subsequenceArray {

    public static boolean subsequenceArray()
    {
        /*
        * Initialization: We start by initializing first and second to a very large value (Integer.MAX_VALUE).
            Iteration: We iterate through each number in the array:
            Update first if the current number is smaller.
            Update second if the current number is greater than first but smaller than second.
            Return true if a number greater than second is found.
            Result: If the loop completes without finding a valid triplet, return false.

        * but in this case it will return first=2, second=6 and third=30
        * * */

        int[] array = {12, 11, 10, 5, 6, 2, 30};
        Stack<Integer> subsequence = new Stack<>();

        subsequence.push(array[0]);
        int first=Integer.MAX_VALUE, second=Integer.MAX_VALUE;

        for(int num : array)
        {
            if(num <= first)
                first = num;
            else if(num <= second)
                second = num;
            else
                return true;
        }
       return false;
    }

    public static int[] findIncreasingTriplet(int[] arr) {
        if (arr == null || arr.length < 3) {
            return new int[0]; // Return an empty array if input is invalid
        }

        // Arrays to store the smallest elements from the left and right
        int n = arr.length;
        int[] leftMin = new int[n];
        int[] rightMax = new int[n];

        // Fill leftMin array
        leftMin[0] = arr[0];
        for (int i = 1; i < n; i++) {
            leftMin[i] = Math.min(leftMin[i - 1], arr[i]);
        }

        // Fill rightMax array
        rightMax[n - 1] = arr[n - 1];
        for (int i = n - 2; i >= 0; i--) {
            rightMax[i] = Math.max(rightMax[i + 1], arr[i]);
        }

        // Find the triplet
        for (int j = 1; j < n - 1; j++) {
            if (arr[j] > leftMin[j - 1] && arr[j] < rightMax[j + 1]) {
                return new int[]{leftMin[j - 1], arr[j], rightMax[j + 1]};
            }
        }

        return new int[0]; // Return an empty array if no triplet is found
    }


    public static void main(String[] args)
    {
        System.out.println(subsequenceArray());

        int[] arr = {1, 2, 3, 4};
        int[] result = findIncreasingTriplet(arr);

        if (result.length == 3) {
            System.out.println(1); // A valid triplet was found
            System.out.println("Triplet: " + result[0] + ", " + result[1] + ", " + result[2]);
        } else {
            System.out.println(0); // No valid triplet was found
        }
    }
}

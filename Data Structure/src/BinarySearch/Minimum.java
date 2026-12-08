package BinarySearch;

import java.util.Arrays;

/**
 * Minimum in Rotated Sorted Array:
 * Given a rotated sorted array, find the minimum element.
 * The array is guaranteed to have at least one element.
 *
 * Example: For array [10, 9, 8, 7, 6, 1, 2, 3, 4, 5],
 * the minimum element is 1.
 */
public class Minimum {

    public static int findMin(int[] array)
    {
        int low=0, high = array.length-1, min=Integer.MAX_VALUE;

        while(low <= high)
        {
            int mid = (low + high) / 2;

            // Check if the array is already sorted
            if(array[low] <= array[high])
            {
                min = Math.min(min, array[low]);
                return min;
            }

            // If left part is already sorted then pick the minimum from it and search in the right part
            if(array[low] <= array[mid])
            {
                min = Math.min(min, array[low]);
                low = mid + 1;
            }
            // If right part is already sorted then pick the minimum from it and search in the left part
            else
            {
                min = Math.min(min, array[mid]);
                high = mid + 1;
            }
        }
        return min;
    }

    public static void main(String[] args) {
        int[] arr = {4, 5, 6, 7, 8, 9, 10, 1, 2, 3};
        int min = findMin(arr);
        System.out.println("Minimum element is: " + min);
    }
}

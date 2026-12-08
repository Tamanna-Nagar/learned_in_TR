package BinarySearch;

import java.security.KeyPair;

/**
 * First and Last Occurrence: Find the first and last occurrence of a target value in a sorted array.
 *
 * Example: For array [1, 2, 2, 3, 4, 5, 5, 6] and target 2,
 * the first occurrence index is 1 and the last occurrence index is 2.
 */
public class FirstAndLastOccurence {
    public static int findFirstOccurrence(int[] array, int target)
    {
        int low=0, high=array.length-1, first=-1;

        while(low <= high)
        {
            int mid = (low + high) / 2;

            if(array[mid] == target)
            {
                first = mid;
                high = mid - 1;
            }
            else if(array[mid] < target)
            {
                low = mid + 1;
            }
            else
            {
                high = mid - 1;
            }
        }
        return first;
    }

    public static int findLastOccurrence(int[] array, int target)
    {
        int low=0, high=array.length-1, last=-1;

        while(low <= high){
            int mid = (low + high) / 2;

            if(array[mid] == target)
            {
                last = mid;
                low = mid + 1;
            }
            else if(array[mid] < target)
            {
                low = mid + 1;
            }
            else
            {
                high = mid - 1;
            }
        }
        return last;
    }

    public static void main(String[] args) {
        int[] array = {1, 2, 2, 3, 4, 5, 5, 6};
        int target = 8;
        int firstIndex = findFirstOccurrence(array, target);
        if(firstIndex == -1)
            System.out.println("Target not found in the array: {" + firstIndex + ", " + firstIndex + "}");
        else{
            int lastIndex = findLastOccurrence(array, target);
            System.out.println("Target found in the array: {" + firstIndex + ", " + lastIndex + "}");
        }
    }
}

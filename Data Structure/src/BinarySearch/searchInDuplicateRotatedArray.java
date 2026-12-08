package BinarySearch;

/* Search in Duplicate Rotated Array:
 * Given a rotated sorted array with duplicate elements,
 * find the index of a target element.
 *
 * Example: For array [2, 5, 6, 0, 0, 1, 2] and target 0,
 * the index is 3 or 4 (since there are duplicates).
 */
public class searchInDuplicateRotatedArray {

    public static boolean search(int[] array, int target)
    {
        int low=0, high=array.length-1;
        boolean isPresent=false;

        while(low <= high)
        {
            int mid = (low + high) / 2;

            if(target == array[mid])
            {
                return true; // Target found
            }
            if(array[low] == array[mid]  && array[mid] == array[high])
            {
                 low = low + 1;
                 high = high - 1; // Skip duplicates
                 continue;
            }

            if(array[low] <= array[mid])
            {
                if(array[low] <= target && target <= array[mid])
                    high = mid - 1;
                else
                    low = mid + 1;
            }
            else
            {
                if(array[mid] <= target && target <= array[high])
                    low = mid + 1;
                else
                    high = mid - 1;
            }
        }
        return isPresent;
    }

    public static void main(String[] args) {
        int[] arr = {2, 5, 6, 0, 0, 1, 2};
        int target = 8;
        boolean result = search(arr, target);
        System.out.println("Index of " + target + ": " + result);
    }
}

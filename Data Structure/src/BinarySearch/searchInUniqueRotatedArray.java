package BinarySearch;

/* Search in Unique Rotated Array:
 * Given a rotated sorted array with unique elements,
 * find the index of a target element.
 *
 * Example: For array [4, 5, 6, 7, 0, 1, 2] and target 0,
 * the index is 4.
 */
public class searchInUniqueRotatedArray {
    public static int search(int[] array, int target)
    {
        int low=0, high=array.length-1, index=-1;

        while(low <= high)
        {
            int mid = (low+high)/2;

            if(target == array[mid])
            {
                index = mid;
            }

            // Check if the left half is sorted
            if(array[low] <= array[mid]) //
            {
                if(array[low] <= target && target <= array[mid])
                {
                    high = mid - 1; // target is in the left half
                }
                else
                {
                    low = mid + 1; // target is in the right half
                }
            }
            else // Right half is sorted
            {
                if(array[mid] <= target && target <= array[high])
                {
                    low = mid + 1; // target is in the right half
                }
                else
                {
                    high = mid - 1; // target is in the left half
                }
            }
        }
        return index;
    }
    public static void main(String[] args) {
        int[] arr = {4, 5, 6, 7, 8, 1, 2};
        int target = 6;
        int result = search(arr, target);
        System.out.println("Index of " + target + ": " + result);
    }
}

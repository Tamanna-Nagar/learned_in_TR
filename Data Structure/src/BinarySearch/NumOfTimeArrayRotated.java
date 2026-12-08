package BinarySearch;

/**
 * Count the number of times a sorted array is rotated.
 *
 * Example: For array [4, 5, 6, 7, 0, 1, 2], it is rotated 4 times.
 */
public class NumOfTimeArrayRotated {
    public static int countRotations(int[] array){
        int low = 0, high = array.length-1, count=0;

        while(low <= high)
        {
            int mid = (low + high) / 2;

            if(array[low] <= array[mid])
            {
                count = low;
                low = mid + 1;
            }
            else
            {
                count = mid;
                high = mid - 1;
            }
        }

        return count;
    }
    public static void main(String[] args) {
        int[] arr = {4, 5, 6, 7, 0, 1, 2};
        int rotations = countRotations(arr);
        System.out.println("Number of times the array is rotated: " + rotations);
    }
}

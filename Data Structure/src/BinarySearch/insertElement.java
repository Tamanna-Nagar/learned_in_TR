package BinarySearch;

/*
    * This code finds the position where an element should be inserted in a sorted array
    * to maintain the sorted order.
    * It uses a binary search approach to efficiently find the correct index.
 */
public class insertElement {

    public static int findInsertPosition(int[] array, int element){
        int low=0, high=array.length-1, index=array.length;

        while(low <= high)
        {
            int mid = (low + high) / 2;

            if(array[mid] >= element)
            {
                index = mid; // Update index to mid if element is less than or equal to mid
                high = mid - 1; // Search in the left half
            }
            else {
                low = mid + 1;
            }
        }
        return index; // Return the index where the element should be inserted
    }

    public static void main(String[] args) {
        int[] arr = {1, 3, 5, 7, 9};
        int element = 2;
        int position = findInsertPosition(arr, element);
        System.out.println("Element " + element + " should be inserted at index: " + position);
    }
}

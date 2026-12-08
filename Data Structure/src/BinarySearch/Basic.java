package BinarySearch;

public class Basic {

    public static int binarySearch(int[] array, int target)
    {
        int low=0, high=array.length-1;

        while(low <= high)
        {
            int mid = (low + high) / 2;
            if(array[mid] == target) return mid;
            else if(target > array[mid])  low = mid + 1;
            else high = mid - 1;
        }
        return -1;
    }

    public static int recursiveBinarySearch(int[] array, int low, int high, int target)
    {
       if(low > high){
           return -1;
       }

       int mid = (low+high)/2;

       if(array[mid] == target) return mid;
       else if(target > array[mid]){
           return recursiveBinarySearch(array, mid+1, high, target);
       }
       return recursiveBinarySearch(array, low, mid-1, target);
    }

    public static void main(String[] args) {
        int[] array = {3, 4, 6, 7, 9, 12, 16, 17};
        int target = 13;
        int result = binarySearch(array, target);
        System.out.println("Element found at index: " + result);

        int recursiveResult = recursiveBinarySearch(array, 0, array.length - 1, target);
        System.out.println("Element found at index (recursive): " + recursiveResult);
    }
}

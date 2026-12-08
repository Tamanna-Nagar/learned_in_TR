package BinarySearch;

/* Ceil: The smallest number which is >= target
 * in a sorted array without violating the order.
 *
 * Example: For array [3, 4, 6, 7, 9, 12, 16, 17] and target 13,
 * so here 16 >= 13 , 17 >= 13 but 16 is the smallest and first element that satisfies the condition,
 * the ceil index is 6. And ceil number is 16.
*/
public class Ceil {
    public static int ceil(int[] array, int target)
    {
        int low=0, high=array.length-1, answer=-1;

        while(low <= high)
        {
            int mid = (low + high) / 2;
            if(array[mid] >= target)
            {
                answer = array[mid];
                high = mid - 1;
            }
            else {
                low = mid + 1;
            }
        }
        return answer;
    }
    public static void main(String[] args) {
        int[] array = {3, 4, 6, 7, 9, 12, 16, 17};
        int target = 20;
        int result = ceil(array, target);
        if(result == -1)
        {
            System.out.println("Ceil not found for target: " + target);
        }
        else
            System.out.println("Ceil index: " + result);
    }
}

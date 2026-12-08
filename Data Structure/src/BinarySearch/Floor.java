package BinarySearch;
/* Floor: The largest number which is <= target
 * in a sorted array without violating the order.
 *
 * Example: For array [3, 4, 6, 7, 9, 12, 16, 17] and target 13,
 * so here 9 <=13, 12 <= 13 , but 12 is the largest number that satisfies the condition.
 * the Floor is 12.
 */
public class Floor {

    public static int floor(int[] array, int target){
        int low=0, high=array.length-1, answer=-1;

        while(low <= high)
        {
            int mid = (low + high) / 2;
            if(array[mid]  <= target)
            {
                answer = array[mid];
                low = mid + 1;
            }
            else {
                high = mid - 1;
            }
        }
        return answer;
    }
    public static void main(String[] args) {
        int[] array = {3, 4, 6, 7, 9, 12, 16, 17};
        int target = 13;
        int result = floor(array, target);
        if(result == -1)
        {
            System.out.println("Floor not found for target: " + target);
        }
        else
            System.out.println("Floor index: " + result);
    }
}

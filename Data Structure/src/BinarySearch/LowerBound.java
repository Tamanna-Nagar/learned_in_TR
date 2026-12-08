package BinarySearch;

/* Lower Bound: The smallest index which is >= target
 * in a sorted array without violating the order.
 *
 * Example: For array [3, 4, 6, 7, 9, 12, 16, 17] and target 13,
 * so here 16 >= 13 , 17 >= 13 but 16 is the smallest and first element that satisfies the condition,
 * the lower bound index is 6.
 */
public class LowerBound {

    public static int lowerBound(int[] array, int target){
        int low=0, high=array.length-1, answer=array.length; // answer hypothetically initialized to array length

        while(low <= high)
        {
            int mid = (low + high ) / 2;
            if(array[mid ] >= target)
            {
                answer = mid; // found a candidate for lower bound. Set index as answer;
                high = mid - 1; // try to find a smaller index
            }
            else {
                low = mid + 1; // target is greater than mid, so we need to search in the right halflow = mid + 1
            }
        }
        return answer;
    }

    public static void main(String[] args) {
        int[] array = {3, 4, 6, 7, 9, 12, 16, 17};
        int target = 13;
        int result = lowerBound(array, target);
        System.out.println("Lower bound index: " + result);
    }
}

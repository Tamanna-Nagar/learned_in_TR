package TwoPointer_SlidingWindow;

public class LongestSubArrayWhere {
    // This is a brute force approach to find the longest subarray with sum less than or equal to k
    // Time complexity: O(n^2)
    // Space complexity: O(1)
    // This approach is not optimal for large arrays.
    // In this approach we are using two nested loops to find the longest subarray with sum less than or equal to k.
    // The outer loop iterates through the array and the inner loop iterates through the remaining elements to find the sum of the subarray.
    // If the sum is less than or equal to k, we update the maxLength variable with the length of the subarray.
    // If the sum is greater than k, we break the inner loop as there is no need to check further as the sum will only increase.
    // For large arrays, we can use a sliding window approach to find the longest subarray with sum less than or equal to k in O(n) time.
    // The sliding window approach is more efficient as it reduces the time complexity to O(n) and space complexity to O(1).
    public static int longestSubArrayWhereSumLessThanOrEqualToK(int[] arr, int k) {
        int n = arr.length, maxLength = 0, sum=0;
        for(int i=0; i<n; i++){
            sum=0;
            for(int j=i; j<n; j++){
                sum = sum + arr[j]; // sum of elements from i to j
                if(sum <= k)
                {
                    maxLength = Math.max(maxLength, j-i+1);
                }
                else if(sum > k)
                {
                    break; // no need to check further as the sum will only increase
                }
            }
        }
        return maxLength;
    }


    // This is a sliding window approach to find the longest subarray with sum less than or equal to k
    // In this approach we are using two pointers to find the longest subarray with sum less than or equal to k.
    // The left pointer is used to keep track of the start of the subarray and the right pointer is used to keep track of the end of the subarray.
    // We start with both pointers at the beginning of the array and move the right pointer to the right until the sum of the subarray is less than or equal to k.
    // If the sum is greater than k, we move the left pointer to the right until the sum is less than or equal to k.
    // We keep track of the maximum length of the subarray with sum less than or equal to k.
    // The time complexity of this approach is O(n) and space complexity is O(1).
    // This approach is more efficient than the brute force approach as it reduces the time complexity to O(n) and space complexity to O(1).
    public static int longestSubArrayWhereSumLessThanOrEqualTo(int[] arr, int k) {
        int l=0, r=0, maxLength=0, sum=0;
        while(r < arr.length){
            sum = sum + arr[r]; // sum of elements from l to r

            // if the question is find out the subarray then have to shrink it with WHILE loop. but to return maxLength IF is more optimized sol.
            // no need to shrink more, just increase the r and go for better answer than current one. just go one by one step ahead. don't shrink in loop more than once. 
            if(sum > k){  // using while TC: o(2n) and SC: o(1)
                sum = sum - arr[l];
                l++; // move the left pointer to the right
            }
            if(sum <= k)
            {
                maxLength = Math.max(maxLength, r-l+1);
                // if need to return subarray then use below code
                //int[] subArray = Arrays.copyOfRange(arr, l, r+1);
                //System.out.println("Subarray: " + Arrays.toString(subArray));
            }
            r++;
        }
        return maxLength;
    }

    public static void main(String[] args) {
        int[] arr = {2, 5, 1, 7, 10};
        int sum = 14;
        System.out.println("Longest subarray length: " + longestSubArrayWhereSumLessThanOrEqualToK(arr, sum));
        System.out.println("Longest subarray length: " + longestSubArrayWhereSumLessThanOrEqualTo(arr, sum));
    }
}

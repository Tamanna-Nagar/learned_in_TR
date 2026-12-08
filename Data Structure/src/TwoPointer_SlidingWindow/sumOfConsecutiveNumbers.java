package TwoPointer_SlidingWindow;

// Problem: Maximum Sum of Consecutive Numbers
// Link: https://leetcode.com/problems/maximum-sum-of-consecutive-numbers-in-a-array/
// Given an integer array nums and an integer k, return the maximum sum of a subarray of size k.
// example of SLIDING window : window has k elements with left and right pointer.
public class sumOfConsecutiveNumbers {
    public static int maxSumOfConsecutiveNumbers(int[] nums, int k){
       int l=0, r=k-1, sum=0, maxsum=0;

       for(int i=l;i<=r;i++){
           sum = sum + nums[i]; // traverse from left side till k value and store the sum
       }
       maxsum = sum;

       //
       while(r < nums.length-1){
              sum = sum - nums[l];
              l++;
              r++;
              sum = sum + nums[r];
              maxsum = Math.max(maxsum, sum);
       }
       return maxsum;
    }
    public static void main(String[] args) {
        int maxSum = sumOfConsecutiveNumbers.maxSumOfConsecutiveNumbers(new int[]{-1, 2, 3, 3, 4, 5, -1}, 4);
        System.out.println("Maximum Sum of Consecutive Numbers: " + maxSum);
    }
}

package Stack;

import java.util.Stack;


// too tough to understand
// Problem: Sum of Subarray Minimum
// Link: https://leetcode.com/problems/sum-of-subarray-minimums/
// Given an array of integers arr, find the sum of the minimums of every subarray of arr.
public class SumOfSubarrayMinimum {

    public int sumOfSubarrayMinimum(int[] arr){
        int[] nextSmaller = nextSmallerElement(arr);
        int[] previousSmaller = previousSmallerElement(arr);
        int n = arr.length, total=0, mod=1000000007; ;

        for(int i=0; i<n; i++)
        {
            int left = i - previousSmaller[i];
            int right = nextSmaller[i] - i;
            total = (total + (arr[i] * left * right) % mod) % mod;
        }
        return total;
    }

    public int[] nextSmallerElement(int[] arr){
        int n = arr.length;
        int[] nse = new int[n];
        Stack<Integer> st = new Stack<>();

        for(int i=n-1 ; i>=0 ; i--){
            while(!st.empty() && st.peek() >= arr[i])
            {
                st.pop();
            }
            if(st.empty())
                nse[i] = n;
            else
                nse[i] = st.peek();
            st.push(i);
        }
        return nse;
    }

    public int[] previousSmallerElement(int[] arr){
        int n = arr.length;
        int[] pse = new int[n];
        Stack<Integer> st = new Stack<>();

        for(int i=0; i<n; i++){
            while(!st.isEmpty() && st.peek() >= arr[i])
            {
                st.pop();
            }
            if(st.empty())
                pse[i] = -1;
            else
                pse[i] = st.peek();
            st.push(i);
        }
        return pse;
    }

    public static void main(String[] args) {
        SumOfSubarrayMinimum sumOfSubarrayMinimum = new SumOfSubarrayMinimum();
        int[] arr = {11,81,94,43,3};
        int result = sumOfSubarrayMinimum.sumOfSubarrayMinimum(arr);
        System.out.println("Sum of Subarray Minimums: " + result);
    }
}

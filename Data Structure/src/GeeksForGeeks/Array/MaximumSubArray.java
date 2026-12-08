package GeeksForGeeks.Array;

import java.util.*;

public class MaximumSubArray
{
    public static void MaximumSubArray()
    {
        int[] array = {-1, -2};
        int n = array.length;

        int max = Integer.MIN_VALUE;
        int sum =0;
        HashMap<Integer, List<Integer>> sublist = new HashMap<>();
        List<Integer> currentSubList = new ArrayList<>();

        for(int i=0; i<n; i++)
        {
            if(array[i] > 0)
            {
                sum = sum + array[i];
                currentSubList.add(array[i]);
            }
            else
            {
                if(!currentSubList.isEmpty())
                {
                    sublist.put(sum, new ArrayList<>(currentSubList));
                }
                currentSubList.clear();
            }
        }

        List<Integer> maxSubarray = new ArrayList<>();
        for(Map.Entry<Integer, List<Integer>> entry : sublist.entrySet())
        {
            int KeySum = entry.getKey();
            List<Integer> keyArray = entry.getValue();

            if(KeySum > max || (KeySum == sum && keyArray.size() > maxSubarray.size()))
            {
                max = KeySum;
                maxSubarray = keyArray;
            }
        }

        if(sum == Integer.MIN_VALUE)
        {
            System.out.println(-1);
        }
        else
        {
            System.out.println(maxSubarray);
        }
    }

    public static int[] findMaxNonNegativeSubarray(int[] arr) {
        if (arr == null || arr.length == 0) {
            return new int[]{-1}; // Return -1 if the array is empty or null
        }

        int maxSum = -1;
        int maxLength = 0;
        int startIndex = -1;

        int currentSum = 0;
        int currentStart = 0;

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] >= 0) {
                currentSum += arr[i];
                if (currentSum > maxSum || (currentSum == maxSum && (i - currentStart + 1) > maxLength)) {
                    maxSum = currentSum;
                    maxLength = i - currentStart + 1;
                    startIndex = currentStart;
                }
            } else {
                currentSum = 0;
                currentStart = i + 1;
            }
        }

        if (maxSum == -1) {
            return new int[]{-1}; // Return -1 if no non-negative subarray was found
        }

        // Return the subarray with the maximum sum
        return Arrays.copyOfRange(arr, startIndex, startIndex + maxLength);
    }


    public static void main(String[] args) {
        MaximumSubArray();

        int[] arr1 = {1, 2, 3};
        System.out.println(Arrays.toString(findMaxNonNegativeSubarray(arr1))); // Output: [1, 2, 3]

        int[] arr2 = {1, 2, -3, -4, -5, -6, 1, 1, 1};
        System.out.println(Arrays.toString(findMaxNonNegativeSubarray(arr2))); // Output: [7, 8, 9]

        int[] arr3 = {-1, -2, -3};
        System.out.println(Arrays.toString(findMaxNonNegativeSubarray(arr3))); // Output: [-1]

        int[] arr4 = {1, 2, 3, -1, 4, 5, 6};
        System.out.println(Arrays.toString(findMaxNonNegativeSubarray(arr4))); // Output: [4, 5, 6]
    }
}

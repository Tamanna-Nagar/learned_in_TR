package GeeksForGeeks.Array;

import java.util.*;

public class majorityElement {

    public static void majorityElement()
    {
        int[] array = {7};
        HashMap<Integer, Integer> set = new HashMap<Integer, Integer>();
        for(int i=0; i<array.length; i++)
        {
            int length=0;
            if(!set.containsKey(array[i]))
            {
                for(int j=i; j<array.length; j++)
                {
                    if(array[i] == array[j])
                    {
                        set.put(array[i], ++length);
                    }
                }
            }
        }
        int maxKey = 0;
        int maxValue = set.size()/2;

        for(Map.Entry<Integer, Integer> entry : set.entrySet())
        {
            if(entry.getValue() > maxValue) {
                maxValue = entry.getValue();
                maxKey = entry.getKey();
            }
        }
        System.out.println(maxKey);
    }

    public static int findMajorityElement(int[] arr) {
        if (arr == null || arr.length == 0) {
            return -1; // Return -1 if the array is empty or null
        }

        // Step 1: Find a candidate for majority element
        int count = 0;
        int candidate = -1;

        for (int num : arr) {
            if (count == 0) {
                candidate = num;
                count = 1;
            } else if (num == candidate) {
                count++;
            } else {
                count--;
            }
        }

        // Step 2: Verify if the candidate is a majority element
        count = 0;
        for (int num : arr) {
            if (num == candidate) {
                count++;
            }
        }
        boolean max = count > arr.length / 2;
        if(max)
        {
            return candidate;
        }
        else
            return -1;
    }

    public static void main(String[] args) {
        majorityElement();

        int[] arr1 = {1, 1, 2, 1, 3, 5, 1};
        System.out.println(findMajorityElement(arr1)); // Output: 1

        int[] arr2 = {7};
        System.out.println(findMajorityElement(arr2)); // Output: 7

        int[] arr3 = {3, 3, 4, 2, 4, 4, 2, 4, 4, 3};
        System.out.println(findMajorityElement(arr3)); // Output: 4

        int[] arr4 = {1, 2, 3};
        System.out.println(findMajorityElement(arr4)); // Output: -1 (No majority element)
    }
}

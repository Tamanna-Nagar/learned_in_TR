package LeetCode;

import java.util.HashMap;
import java.util.Map;

public class TwoSum {
    public int[] twoSum(int[] nums, int target) {
        int[] result = new int[2];

        //brute force
        /*for(int i=0;i<=nums.length-2;i++)
        {
            for(int j=i+1; j<=nums.length-1; j++)
            {
                if(nums[i]+nums[j]==target)
                {
                    result[0] = i;
                    result[1] = j;
                    return result;
                }
            }
        }*/
        //Optimised
        Map<Integer, Integer> map = new HashMap<>();
        for(int i=0; i<nums.length; i++)
        {
            int complement = target - nums[i];
            if(map.containsKey(complement))
            {
                return new int[]{map.get(complement), i};
            }
            map.put(nums[i], i);
        }

        return result;
    }


    public static void main(String[] args) {
        TwoSum object = new TwoSum();
        int[] nums = object.twoSum(new int[]{3, 3}, 6);

        for(int i : nums)
        {
            System.out.println(i);
        }
    }
}

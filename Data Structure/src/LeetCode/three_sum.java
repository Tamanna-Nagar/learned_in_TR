package LeetCode;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class three_sum
{
    public List<List<Integer>> threeSum(int[] nums)
    {
        List<List<Integer>> ans = new ArrayList<>();
        Arrays.sort(nums);

        for(int i=0; i<nums.length-2; i++)
        {
            int left = i+1, right=nums.length-1;;
            while (left < right)
            {
                int sum = nums[i] + nums[left] + nums[right];
                if (sum == 0) {
                    ans.add(new ArrayList<>(List.of(nums[i], nums[left], nums[right]))); left++;
                }
                else if(sum < 0)
                    left++;
                else
                    right--;
            }
        }
        return ans.stream().distinct().toList();
    }

    public static void main(String[] args) {
        three_sum object = new three_sum();
        List<List<Integer>> nums = object.threeSum(new int[]{-1,0,1,2,-1,-4});

        for(List<Integer> i : nums)
        {
            System.out.println(i);
        }
    }
}

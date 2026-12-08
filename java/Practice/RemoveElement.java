package Practice;

import java.util.Arrays;
import java.util.Vector;

public class RemoveElement {
    public static int removeElement(int[] nums, int val){
        int k = 0;
        // If Passed as Vector
        /*for (int i =0; i<nums.size(); i++)
        {
            if(nums.get(i) == val){
                nums.remove(i);
                i = i-1;
                continue;
            }
            k += 1;
        }
        System.out.println(nums);
        return k;*/
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] != val) {
                nums[k] = nums[i];
                k++;
            }
        }
        nums = Arrays.copyOf(nums, k);
        for (int i = 0; i<nums.length; i++){
            System.out.println(nums[i]);
        }
        return k;
    }

    public static void main(String[] args) {
        int[] nums = {1,2,2,3,4,5}; // Input array
        int val = 2; // Value to remove
        int k = removeElement(nums, val);
        System.out.println("K: "+ k);
    }
}


package Programming;

import java.util.HashMap;
import java.util.HashSet;

public class findDuplicateNumber {
    public static int findDuplicate(int[] nums)
    {
        HashSet<Integer> seen = new HashSet<>();
        for(int num : nums){
            if(seen.contains(num)){
                return num;
            }
            seen.add(num);
        }
        return -1;
    }

    public static void main(String[] args) {
        int[] nums = {1, 3, 4, 5, 2}; // Input array
        int duplicate = findDuplicate(nums);
        System.out.println("Duplicate Number: " + duplicate);
    }
}

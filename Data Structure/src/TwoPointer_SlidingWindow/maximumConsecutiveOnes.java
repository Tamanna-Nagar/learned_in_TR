package TwoPointer_SlidingWindow;

public class maximumConsecutiveOnes {

    // Approach2
    public static int findMaxConsecutiveOnes(int[] nums, int k){
        int l=0, r=0, maxLenght=0, zeroes=0;

        while(r < nums.length-1)
        {
            // Count the number of zeroes in the current window
            if(nums[r] == 0)
            {
                zeroes++;
            }

            // If the number of zeroes exceeds k, move the left pointer to reduce the window size
            // until we have at most k zeroes in the window
            while(zeroes > k){
                if(nums[l] == 0){
                    zeroes--;
                }
                l++;
            }

            // If the number of zeroes is less than or equal to k, calculate the length of the current window
            // and update the maximum length if necessary
            if(zeroes <= k)
            {
                int length = r -l + 1;
                maxLenght = Math.max(maxLenght, length);
            }
            r++;
        }
        return maxLenght;
    }

    // Approach3:
    // This approach is similar to the previous one, but it uses a different condition for the while loop of the left pointer.
    public static int findTheMaxConsecutiveOnes(int[] nums, int k){
        int l=0, r=0, maxLenght=0, zeroes=0;

        while(r < nums.length-1)
        {
            // Count the number of zeroes in the current window
            if(nums[r] == 0)
            {
                zeroes++;
            }

            // If the number of zeroes exceeds k, move the left pointer to reduce the window size
            if(zeroes > k){
                if(nums[l] == 0){
                    zeroes--;
                }
                l++;
            }

            // If the number of zeroes is less than or equal to k, calculate the length of the current window
            // and update the maximum length if necessary
            if(zeroes <= k)
            {
                int length = r -l + 1;
                maxLenght = Math.max(maxLenght, length);
            }
            r++;
        }
        return maxLenght;
    }

    // Approach3:

    public static void main(String[] args) {
        int[] nums = {1, 1, 1, 0, 0, 0, 1, 1, 1, 1, 0};
        System.out.println(findMaxConsecutiveOnes(nums, 2));
        System.out.println(findTheMaxConsecutiveOnes(nums, 2));
    }
}

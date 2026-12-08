package TwoPointer_SlidingWindow;

import java.util.Arrays;

public class longestSubstringWithoutRepeatingCharacters {

    public static int lengthOfLongestSubstring(String str)
    {
        int maxLength= 0, l = 0, r = 0, n = str.length();
        int[] hash = new int[128];

        // No need to initialize hash as -1; use a default value for comparison
        Arrays.fill(hash, -1);

        /*for (int i = 0; i < hash.length; i++) {
            hash[i] = -1;
        }*/

        while(r < n-1)
        {
            char currentChar = str.charAt(r);
            // this block is to check if the character is already present in the hash
            // if it is present then we need to update the left pointer
            // if the character is not present then we can continue to expand the right pointer
            if(hash[currentChar] != -1)
            {
                if(hash[currentChar] >= l)
                {
                    l = hash[currentChar] + 1;
                }
            }
            maxLength = Math.max(maxLength, r-l+1);
            hash[currentChar] = r;
            r++;
        }

        return maxLength;
    }

    public static void main(String[] args) {
        String s = "cabdzabcd";
        int result = lengthOfLongestSubstring(s);
        System.out.println("Length of the longest substring without repeating characters: " + result);
    }
}

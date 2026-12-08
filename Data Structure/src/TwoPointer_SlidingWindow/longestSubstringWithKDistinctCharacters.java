package TwoPointer_SlidingWindow;

import java.util.HashMap;
import java.util.Map;

public class longestSubstringWithKDistinctCharacters
{
    public static int lengthOfLongestSubstringWithKDistinctCharacters(String str, int k)
    {
        int l=0, r=0, maxLength=0;
        Map<Character, Integer> map = new HashMap<>();

        while(r < str.length() - 1)
        {
            map.put(str.charAt(r), map.getOrDefault(str.charAt(r), 0) + 1);
            if(map.size() > k)
            {
                map.put(str.charAt(l), map.getOrDefault(str.charAt(l), 0) - 1);  // decrease the count of the character at the left pointer
                if(map.get(str.charAt(l)) == 0){
                    map.remove(str.charAt(l)); // remove the character from the map if its count is zero
                }
                l++;
            }

            if(map.size() <= k)
            {
                int length = r - l + 1;
                maxLength = Math.max(length, maxLength);
            }
            r++;
        }

        return maxLength;
    }

    public static void main(String[] args) {
        String s = "aaabbccd";
        int k = 2;
        int result = lengthOfLongestSubstringWithKDistinctCharacters(s, k);
        System.out.println("Length of the longest substring with " + k + " distinct characters: " + result);
    }
}

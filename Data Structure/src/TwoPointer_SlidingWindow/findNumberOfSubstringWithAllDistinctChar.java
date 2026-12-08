package TwoPointer_SlidingWindow;

import java.util.Arrays;

public class findNumberOfSubstringWithAllDistinctChar {

    public static int findSubstringWithAllDistinctChars(String s)
    {
        int count=0, n = s.length();
        int[] lastSeen = new int[3]; // Assuming ASCII characters

        // Initialize lastSeen array to -1 for all characters
        Arrays.fill(lastSeen, -1);

        // Iterate through the string to find the last seen index of each character
        for(int i=0; i<n; i++){
            // Only consider characters 'a', 'b', and 'c'
            char character = s.charAt(i);

            lastSeen[character - 'a'] = (char) i; // Store the last seen index of each character

            // Check if all three characters have been seen
            if(lastSeen[0] != -1 && lastSeen[1] != -1 && lastSeen[2] != -1) {
                // If all three characters have been seen, we can count the substring
                // The count of valid substrings ending at index i is determined by the minimum last seen index
                count = count + Math.min(lastSeen[0], Math.min(lastSeen[1], lastSeen[2])) + 1;
            }
        }
        return count;
    }

    public static void main(String[] args) {
        String s = "bbacba";
        System.out.println(findSubstringWithAllDistinctChars(s));
    }
}

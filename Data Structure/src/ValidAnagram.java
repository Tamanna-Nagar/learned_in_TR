import LeetCode.TwoSum;

import java.util.HashMap;
import java.util.Map;

public class ValidAnagram
{
    public boolean isAnagram(String s, String t)
    {

        if (s.length() != t.length()) {
            return false;
        }
        Map<Character, Integer> answer = new HashMap<>();
        for(int i=0; i<s.length(); i++)
        {
            if(answer.containsKey(s.charAt(i)))
                answer.put(s.charAt(i), answer.get(s.charAt(i))+1);
            else
                answer.put(s.charAt(i), 1);
        }

        for(int j=0; j<t.length(); j++)
        {
            if(!answer.containsKey(t.charAt(j)))
                return false;

            int updatedCount = answer.get(t.charAt(j)) - 1;
            if(updatedCount == 0)
                answer.remove(t.charAt(j));
            else
                answer.put(t.charAt(j), updatedCount);
        }

        if(answer.isEmpty())
            return true;
        else
            return false;
    }

    public static void main(String[] args) {
        ValidAnagram object = new ValidAnagram();
        boolean nums = object.isAnagram("Hello", "llohe");
        System.out.println(nums);
    }
}


/**
 * if (s.length() != t.length()) {
 *             return false;
 *         }
 *
 *         Map<Character, Integer> map = new HashMap<>();
 *
 *         for (char c : s.toCharArray()) {
 *             map.put(c, map.getOrDefault(c, 0) + 1);
 *         }
 *
 *         for (char c : t.toCharArray()) {
 *             int count = map.getOrDefault(c, 0);
 *             if (count == 0) {
 *                 return false;
 *             }
 *             map.put(c, count - 1);
 *         }
 */
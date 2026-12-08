package LeetCode;

import java.util.*;

public class GroupAnagram
{
    public List<List<String>> groupAnagrams(String[] strs)
    {
        Map<String, List<String>> answer = new HashMap<>();

        for(int i=0; i<strs.length; i++)
        {
            char[] characterArray = strs[i].toCharArray();
            Arrays.sort(characterArray);
            String key = new String(characterArray);
            answer.computeIfAbsent(key, k -> new ArrayList<>()).add(strs[i]);
        }
        return new ArrayList<>(answer.values());
    }

    public static void main(String[] args) {
        GroupAnagram object = new GroupAnagram();
        String[] strs = new String[]{"eat","tea","tan","ate","nat","bat"};
        List<List<String>> nums = object.groupAnagrams(strs);
        System.out.println(nums);

        for (List s : nums)
        {
            System.out.println(s);
        }
    }
}

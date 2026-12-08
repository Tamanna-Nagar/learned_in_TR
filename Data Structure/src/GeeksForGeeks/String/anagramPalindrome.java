package GeeksForGeeks.String;

import java.util.HashMap;

public class anagramPalindrome
{
    public static void anagramPalindrome()
    {
        String s = "geeksforgeeks";
        HashMap<Character, Integer> map = new HashMap<>();

        /*
        * for (char c : s.toCharArray()) {
            charCount.put(c, charCount.getOrDefault(c, 0) + 1);
        }
        * */
        for(int i=0; i<s.length(); i++)
        {
            if(map.containsKey(s.charAt(i))) {
                int value = map.get(s.charAt(i)) + 1;
                map.put(s.charAt(i), value);
            }
            else
                map.put(s.charAt(i), 1);
        }

        int odd=0;
        for(int num : map.values())
        {
            if(num % 2 != 0)
                odd++;
        }
        if(odd > 1)
            System.out.print("not anagram palindrom");
        else
            System.out.print("anagram palindrom");
    }

    public static void main(String[] args) {
        anagramPalindrome();
    }
}

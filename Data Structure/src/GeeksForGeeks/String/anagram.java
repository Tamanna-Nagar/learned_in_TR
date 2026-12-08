package GeeksForGeeks.String;

import java.util.Stack;

public class anagram
{
    public static void anagram()
    {
        String s1 = "listen", s2 = "lists";
        Stack<Character> presentElements = new Stack<>();

        if(s1.length() != s2.length())
        {
            System.out.println("not anagram");
            return;
        }
        for(int i=0; i<s1.length(); i++)
        {
            if(s1.contains(String.valueOf(s2.toLowerCase().charAt(i))))
            {
                presentElements.push(s2.toLowerCase().charAt(i));
                s2.replace(s2.toLowerCase().charAt(i), ' ');
            }
            else
            {
                System.out.println("not anagram");
                return;
            }
        }
        System.out.println("anagram");
    }

    public static void main(String[] args) {
        anagram();
    }
}

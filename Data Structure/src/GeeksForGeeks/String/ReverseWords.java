package GeeksForGeeks.String;

import java.util.Arrays;

public class ReverseWords
{
    // not working for multiple dots
    public static void reverseWords()
    {
        String s = "..geeks..for.geeks.";
        String answer = "";
        StringBuilder result = new StringBuilder();

        for(int i=s.length()-1; i>=0; i--)
        {
            if(s.charAt(i) == '.' && answer.isEmpty())
            {
                result.reverse();
                answer = answer + result.toString();
                result.delete(0, result.length());
            }
            else if((s.charAt(i) == '.' || i==0) && !answer.isEmpty())
            {
                if(i == 0) result.append(s.charAt(i));
                result.reverse();
                answer = answer + "." + result.toString();
                result.delete(0, result.length());
            }
            else
            {
                if(s.charAt(i) != '.')
                    result.append(s.charAt(i));
            }
        }
        System.out.println(answer);
    }

    public static String reverseWords(String s) {
        if (s == null || s.isEmpty()) {
            return s;
        }

        // Split by one or more dots using regex "\\.+"
        String[] sepratedWords = s.split("\\.+");
        String[] words = Arrays.stream(sepratedWords).filter(word -> !word.isEmpty()).toArray(String[]::new);

        StringBuilder result = new StringBuilder();

        // Loop through the split words array backwards
        for (int i = words.length - 1; i >= 0; i--) {
            // Skip empty tokens that can happen if there are leading dots
            if (!words[i].isEmpty()) {
                result.append(words[i]);

                // Add a single dot separator after every word except the last one
                if (i != 0) {
                    result.append(".");
                }
            }
        }

        /*// Handle edge case where leading dots might cause a trailing dot in our result
        String finalResult = result.toString();
        if (finalResult.endsWith(".")) {
            finalResult = finalResult.substring(0, finalResult.length() - 1);
        }*/

        return result.toString();
    }

    public static void main(String[] args) {
        String s = reverseWords("..home.....");
        System.out.println(s);
    }
}

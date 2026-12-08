package LeetCode;

public class ValidPalindrome
{
    public boolean isPalindrome(String s)
    {
        if(s == "")
            return true;

        char[] array = s.toCharArray();
        StringBuilder cleaned = new StringBuilder();

        for(char c : s.toCharArray())
        {
            if(Character.isLetterOrDigit(c))
            {
                cleaned.append(Character.toLowerCase(c));
            }
        }

        int left=0, right=cleaned.length()-1;
        while(left < right)
        {
            if(cleaned.charAt(left) != cleaned.charAt(right))
            {
                return false;
            }
            left++;
            right--;
        }
        return true;
    }

    public static void main(String[] args) {
        ValidPalindrome object = new ValidPalindrome();
        boolean isPalindrome = object.isPalindrome(" ");
        System.out.println(isPalindrome);
    }
}


/**
 *
 * String forward = cleaned.toString();
 *         String reversed = cleaned.reverse().toString();
 *
 *         return forward.equals(reversed);
 */
package Recursion;

public class Palindrome {

    public static boolean isPalindrome(String str, int i, int size)
    {
        if( i >= size/2)
        {
            return true;
        }
        if(str.charAt(i) != str.charAt(size - i - 1))
        {
            return false;
        }
        return isPalindrome(str, i+1, size);
    }

    public static void main(String[] args) {
        String str = "tamanna";
        boolean isPalindrome = isPalindrome(str, 0, str.length());
        System.out.println("Is the string \"" + str + "\" a palindrome? " + isPalindrome);
    }
}

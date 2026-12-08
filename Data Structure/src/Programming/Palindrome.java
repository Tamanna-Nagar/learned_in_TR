package Programming;

public class Palindrome {
    public static void palindrome(String s){
        if(s.isEmpty() || s==null)
        {
            System.out.println("Please enter a valid string");
            return;
        }
        for(int i=0, j=s.length()-1; i<s.length(); i++,j--)
        {
            if(s.charAt(i) != s.charAt(j))
            {
                System.out.println("The string \"" + s + "\" is not a palindrome.");
                return;
            }
        }
        System.out.println("The string \"" + s + "\" is a palindrome.");
    }
    public static void main(String[] args) {
        String s = "123456";
        palindrome(s);
    }
}

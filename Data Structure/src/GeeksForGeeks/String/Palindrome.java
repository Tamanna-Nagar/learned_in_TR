package GeeksForGeeks.String;

public class Palindrome {
    public static void palindrome()
    {
        String s = "abcdcba";
        int end = s.length();
        boolean flag = false;
        for(int i=0; i<s.length()/2; i++)
        {
            if(s.toLowerCase().charAt(i) == s.toLowerCase().charAt(end-1))
            {
                flag = true;
            }
        }
        System.out.println(flag);
    }
    public static void main(String[] args) {
        palindrome();
    }
}

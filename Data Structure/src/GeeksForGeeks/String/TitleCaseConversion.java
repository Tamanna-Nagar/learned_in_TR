package GeeksForGeeks.String;

public class TitleCaseConversion
{
    public static void titleCaseConversion()
    {
        String s = "gEEks";
        StringBuilder sb = new StringBuilder(s);

        sb.setCharAt(0, Character.toUpperCase(s.charAt(0)));

        for(int i=1; i<s.length()-1; i++)
        {
            if(s.charAt(i) == ' ')
            {
                sb.setCharAt(i+1, Character.toUpperCase(s.charAt(i+1)));
            }
        }
        System.out.println(sb);
    }

    public static void main(String[] args) {
        titleCaseConversion();
    }
}

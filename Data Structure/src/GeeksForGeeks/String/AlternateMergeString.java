package GeeksForGeeks.String;

public class AlternateMergeString
{
    public static void AlternateMergeString()
    {
        String s1 = "Hello", s2 = "Bye";
        StringBuilder sb = new StringBuilder();

        int n = s1.length() + s2.length();
        for(int i=0; i<n; i++)
        {
            if(i < s1.length())
                sb.append(s1.charAt(i));

            if(i < s2.length())
                sb.append(s2.charAt(i));
        }
        System.out.print(sb);
    }

    public static void main(String[] args) {
        AlternateMergeString();
    }
}

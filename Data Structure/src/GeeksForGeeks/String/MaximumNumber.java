package GeeksForGeeks.String;

public class MaximumNumber
{
    public static void maximumNumber()
    {
        String s="abcdefg";
        char[] ch = s.toCharArray();

        String max = "0";
        String currentMax = "";

        for(int i=0; i<ch.length; i++)
        {
            if(Character.isDigit(ch[i]))
            {
                currentMax = currentMax + ch[i];
                if(Integer.parseInt(currentMax) > Integer.parseInt(max))
                {
                    max = currentMax;
                }
            }
            else
                currentMax = "";
        }
        if(Integer.parseInt(max) == 0)
            System.out.print(-1);
        else
            System.out.print(max);
    }

    public static void main(String[] args) {
        maximumNumber();
    }
}

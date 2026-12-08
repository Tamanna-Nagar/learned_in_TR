package GeeksForGeeks.Search;

public class linear
{
    public static void linear()
    {
        int[] array = {1, 2, 3, 4};
        int x = 2;

        for(int i=0; i<array.length; i++)
        {
            if(array[i] == x)
            {
                System.out.println(i);
                return;
            }
        }
        System.out.println(-1);
    }
    public static void main(String[] args) {
        linear();
    }
}

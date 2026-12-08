package GeeksForGeeks.Sort;

public class checkSortedArray
{
    public static void checkSortedArray()
    {
        int[] array = {90, 80, 100, 70, 40, 30};

        for(int i=0; i<array.length-1; i++)
        {
            if(array[i] > array[i+1])
            {
                System.out.println("Not sorted");
                return;
            }
        }
        System.out.println("sorted");
    }
    public static void main(String[] args) {
        checkSortedArray();
    }
}

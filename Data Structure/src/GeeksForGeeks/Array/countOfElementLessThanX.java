package GeeksForGeeks.Array;

public class countOfElementLessThanX {

    public static void countOfElementLessThanX(int num)
    {
        int[] array = {1, 2, 2, 5, 7, 2, 9};
        int count=0;
        for(int n : array)
        {
            if(n <= num)
            {
                count++;
            }
        }
        System.out.println(count);
    }
    public static void main(String[] args) {
        countOfElementLessThanX(2);
    }
}

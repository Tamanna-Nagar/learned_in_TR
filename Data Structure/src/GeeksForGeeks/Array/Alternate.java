package GeeksForGeeks.Array;

import java.util.stream.IntStream;

public class Alternate {

    public static void alternate(){
        int[] array = new int[]{4, 5, 7, 6, 1, 2};
        IntStream.range(0, array.length).filter(i -> i % 2 == 0).map(i -> array[i]).forEach(n -> System.out.print(n + " "));

        for(int i=0; i<array.length; i++)
        {
            if(i % 2 == 0)
            {
                System.out.print(array[i] + " ");
            }
        }
    }

    public static void main(String[] args) {

        alternate();

        int[] array = new int[]{4, 5, 7, 6, 1, 2};

        int min=Integer.MAX_VALUE;
        int max=0;

        for(int i=0; i<array.length; i++)
        {
            if(array[i] < min)
            {
                min = array[i];
            }
            if(array[i] > max)
            {
                max = array[i];
            }
        }

        System.out.println(min);
        System.out.println(max);
    }
}

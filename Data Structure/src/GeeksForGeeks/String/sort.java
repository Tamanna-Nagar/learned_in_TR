package GeeksForGeeks.String;

import java.util.Arrays;
import java.util.Collections;
import java.util.stream.Collectors;

public class sort
{
    public static void sort()
    {
        int[] array = {5, 2, 6, 7, 4, 3};
        array =  sorting(array);
        print(array);

        String s ="for";
        array = new int[s.length()];

        for(int i=0; i<s.length(); i++)
            array[i] = s.charAt(i);

        array =  sorting(array);
        for(int i=0; i<array.length; i++)
            System.out.print((char) array[i]);


    }

    public static void otherWays()
    {
        // 1
        String s ="for";
        char[] chars = s.toCharArray();
        Arrays.sort(chars);

        // 2
        s.chars()                 // IntStream of characters
                .sorted()                  // Sorts by ASCII numeric value
                .mapToObj(c -> String.valueOf((char) c))
                .collect(Collectors.joining());

        // 3
        StringBuilder SB = new StringBuilder(s).reverse();

        // 4
        int n = chars.length;

        // Nested loops manually comparing adjacent characters
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - 1 - i; j++) {
                if (chars[j] > chars[j + 1]) {
                    // Swap characters
                    char temp = chars[j];
                    chars[j] = chars[j + 1];
                    chars[j + 1] = temp;
                }
            }
        }
    }

    public static int[] sorting(int[] array)
    {
        int temp=0;
        for(int i=0; i<array.length-1;i++)
        {
            for (int j = 0; j < array.length - 1 - i; j++)
            {
                // descending
                if (array[j] < array[j + 1])  //  if (array[j] > array[j + 1]) : ascending
                {
                    temp = array[j];
                    array[j] = array[j + 1];
                    array[j + 1] = temp;
                }
            }
        }
        return array;
    }

    public static void print(int[] array)
    {
        for(int num : array)
            System.out.print(num + " ");
    }
    public static void main(String[] args) {
        sort();
    }
}

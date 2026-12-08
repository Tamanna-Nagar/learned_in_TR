package Programming;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class smallestLargetUnsorted
{
    public static void smallestLargetNumber(int[] array){
        int smallest = Integer.MAX_VALUE;
        int largest = 0;

        for(int num : array)
        {
            if(num < smallest)
            {
                smallest = num;
            }
            if( num > largest)
            {
                largest = num;
            }
        }
        System.out.println("Smallest Number is:" + smallest);
        System.out.println("Largest Number is:" + largest);
    }

    public static void main(String[] args) {
        int[] array = {1, 6, 4, 8, 7, 4};
        smallestLargetNumber(array);
        Arrays.sort(array);

        // If the array is sorted:
        System.out.println("Smallest Number is: " + array[0]);
        System.out.println("Largest Number is: " + array[array.length - 1]);

        List<Integer> arrayList = Arrays.asList(1, 6, 4, 8, 7, 4);
        System.out.println("Smallest Number in List is: " + Collections.min(arrayList));
        System.out.println("Largest Number in List is: " + Collections.max(arrayList));
    }
}

package GeeksForGeeks.Array;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class removeRedundantElement {

    public static void removeRedundantElement()
    {
        int[] array = {2, 2, 1, 2, 2};

        int[] uniqueArray = new int[array.length];
        Set<Integer> uniqueValue = new HashSet<>();
        List<Integer> unique = new ArrayList<>();

        int k=0;
        boolean flag=false;
        for(int i=0; i<array.length; i++)
        {
            uniqueValue.add(array[i]);

            if(!unique.contains(array[i]))
            {
                unique.add(array[i]);
            }

            flag=false;
            for(int j=0; j<uniqueArray.length; j++)
            {
                if(array[i] == uniqueArray[j])
                {
                    flag = true;
                }
            }
            if(!flag)
            {
                uniqueArray[k] = array[i];
                k++;
            }
        }
        for (int num: uniqueArray)
        {
            System.out.print(num + " ");
        }
        System.out.println(unique);
        System.out.println(uniqueValue);
    }
    public static void main(String[] args) {
        removeRedundantElement();
    }
}

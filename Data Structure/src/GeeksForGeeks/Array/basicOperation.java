package GeeksForGeeks.Array;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class basicOperation {

    public static boolean insert(List<Integer> number, int num, int index)
    {
        if (index >= 0 && index <= number.size()) {
            number.add(index, num);
            return true;
        } else {
            System.out.println("Index out of bounds");
            return false;
        }
    }

    public static boolean find(List<Integer> number, int num)
    {
        return number.stream().filter(n -> n == num).findFirst().isPresent();
        // return number.contains(num);
    }

    public static boolean delete(List<Integer> number, int num)
    {
        return number.remove((Integer) num);
        /*for(int i=0; i<number.size(); i++)
        {
            if(number.get(i) == num)
            {
                number.remove(i);
                return true;
            }
        }
        return false;*/
    }

    public static void main(String[] args) {
        List<Integer> number = new ArrayList<>(Arrays.asList(1, 2, 4, 8, 6, 3, 4));
        System.out.println(insert(number, 1, 3));;
        System.out.println(find(number, 5));;
        System.out.println(delete(number, 3));
        System.out.println(number);
    }
}

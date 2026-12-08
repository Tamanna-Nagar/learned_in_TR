package Programming;

import java.util.Arrays;
import java.util.HashMap;

public class pairSum100 {
    public static void checkPair(int[] array, int target)
    {
        HashMap<Integer, Integer> map = new HashMap<>();
        for (int num : array)
        {
            int compliment = target - num;
            if(map.containsKey(compliment))
            {
                System.out.println("Pair Found: " + num + " and " + compliment);
            }
            map.put(num, num);
        }

    }
    public static void main(String[] args) {
        int[] array = {30, 70, 20, 80,80, 50, 50, 100, 0};
        int targetSum = 100;
        boolean foundPair = false;
        checkPair(array, targetSum);
    }
}

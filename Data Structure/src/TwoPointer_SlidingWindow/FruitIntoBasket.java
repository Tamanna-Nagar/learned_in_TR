package TwoPointer_SlidingWindow;

import java.util.HashMap;
import java.util.Map;

public class FruitIntoBasket {

    public static int maxFruits(int[] fruits, int k){
        int l=0, r=0, maxLength =0;
        Map<Integer, Integer> map = new HashMap();

        while(r < fruits.length - 1)
        {
            // Add the current fruit to the map or update its count
            map.put(fruits[r], map.getOrDefault(fruits[r], 0) + 1);

            // If the number of different fruits exceeds k, move the left pointer
            if(map.size() > k) // for Approach 2 use here while loop.
            {
                map.put(fruits[l], map.getOrDefault(fruits[l], 0) - 1); // decrease the count of the fruit at the left pointer
                if(map.get(fruits[l]) == 0){
                    map.remove(fruits[l]); // remove the fruit from the map if its count is zero
                }
                l++;
            }

            if(map.size() <= k)
            {
                int length = r - l + 1;
                maxLength = Math.max(length , maxLength);
            }
            r++;
            System.out.println("Adding fruit: " + fruits[r] + " in map at index: " + map);
        }
        return maxLength;
    }

    public static void main(String[] args) {
        int[] fruits = {3, 3, 3, 1 ,2, 1, 1, 2, 3, 3, 4}; // Example array of fruits
        int k = 2; // Maximum number of different fruits allowed in the basket
        System.out.println(maxFruits(fruits, k)); // Output: 4
    }
}

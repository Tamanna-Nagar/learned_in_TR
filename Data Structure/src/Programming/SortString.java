package Programming;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class SortString {
    public static void main(String[] args) {
        List<String> list = Arrays.asList("apple", "banana", "cherry", "date", "elderberry");

        Collections.reverse(list);
        System.out.println("Reversed List: " + list);

        List<String> reversedList = list.stream().sorted(Collections.reverseOrder()).toList();
        System.out.println("Reversed List: " + reversedList);

        List<String> reverseString = new ArrayList<>();
        for(String str : reversedList) { // pass here reversedList or list
            reverseString.add(new StringBuilder(str).reverse().toString());
        }
        System.out.println("Reversed Strings: " + reverseString);
    }
}

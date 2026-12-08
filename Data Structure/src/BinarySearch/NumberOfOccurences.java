package BinarySearch;

/**
 * Number of Occurrences: Count the number of times a target value appears in a sorted array.
 *
 * Example: For array [1, 2, 2, 3, 4, 5, 5, 6] and target 2,
 * the number of occurrences is 2.
 */
public class NumberOfOccurences {
    public static int countOccurrences(int[] array, int target)
    {
        int count=0;

        int first = FirstAndLastOccurence.findFirstOccurrence(array, target);
        if(first == -1)
        {
            return count;
        }
        else
        {
            int last = FirstAndLastOccurence.findLastOccurrence(array, target);
            return last - first + 1; // Calculate the number of occurrences
        }
    }

    /**
     * Main method to test the countOccurrences function.
     */
    public static void main(String[] args) {
        int[] array = {1, 2, 2, 3, 4, 5, 5, 6};
        int target = 10;
        int count = countOccurrences(array, target);
        System.out.println("Number of occurrences of " + target + ": " + count);
    }
}

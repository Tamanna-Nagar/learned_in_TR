package Recursion;

public class Reverse {

    public static void reverseArrayTwoPointer(int i, int j, int[] array) {
        if(i >= array.length / 2)
        {
            return;
        }
        int temp = array[i];
        array[i] = array[j];
        array[j] = temp;
        reverseArrayTwoPointer(i+1, j-1, array);
    }
    /**
     * This method reverses an array using a single pointer approach.
     * It swaps elements from the end of the array towards the beginning.
     *
     * @param array The array to be reversed.
     * @param i The current index from the start of the array.
     * @param n The current index from the end of the array.
     */
    public static void reverseArrayOnePointer(int[] array, int i, int n)
    {
        if(i >= n/2)
        {
            return;
        }
        int temp = array[i];
        array[i] = array[n-i-1];
        array[n-i-1] = temp;
        reverseArrayOnePointer(array, i+1, n);
    }

    public static void main(String[] args) {
        int[] array = {1, 2, 3, 4, 5, 6};
        reverseArrayTwoPointer(0, array.length-1, array);
        for (int i=0; i<array.length; i++){
            System.out.print(array[i] + " ");
        }
        System.out.println();
        int[] array1 = {1, 2, 3, 4, 5, 6};
        reverseArrayOnePointer(array1, 0, array1.length);
        for (int i=0; i<array1.length; i++){
            System.out.print(array1[i] + " ");
        }
    }
}

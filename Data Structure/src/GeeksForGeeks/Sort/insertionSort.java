package GeeksForGeeks.Sort;

public class insertionSort
{
    public static void insertionSort()
    {
        int[] array = {4, 1, 3, 9, 7};
        int temp;

        for(int i=1; i<array.length;i++)
        {
            for(int j=i; j>0; j--)
            {
                if(array[j] < array[j-1])
                {
                    temp = array[j];
                    array[j] = array[j-1];
                    array[j-1] = temp;
                }
                else
                    break;
            }
        }
        for(int num:array)
            System.out.print(num + " ");
    }

    public static void insertionSort(int[] arr) {
        if (arr == null || arr.length <= 1) {
            return;
        }

        int n = arr.length;

        // Start from the second element (index 1)
        for (int i = 1; i < n; i++) {
            int key = arr[i]; // The element currently being inserted
            int j = i - 1;

            // Shift elements of the sorted segment to the right
            // if they are greater than the key
            while (j >= 0 && arr[j] > key) {
                arr[j + 1] = arr[j];
                j = j - 1;
            }

            // Place the key into its correct position
            arr[j + 1] = key;
        }
    }

    public static void main(String[] args) {
        insertionSort();
    }
}

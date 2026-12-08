package GeeksForGeeks.Sort;

public class sort0to2
{
    public static void sort0to2()
    {
        int[] arr = {0, 1, 2, 0, 1, 2};
        int n = arr.length;
        int left = 0, current=0, high=n-1;

        while(current <= high)
        {
            if(arr[current] == 0)
            {
                swap(arr, left, current);
                left++;
                current++;
            }
            else if(arr[current] == 1)
            {
                current++;
            }
            else
            {
                swap(arr, current, high);
                high--;
            }
        }

        for(int num:arr)
            System.out.print(num + " ");
    }

    public static int[] swap(int[] array, int a, int b)
    {
        int temp;
        temp = array[a];
        array[a] = array[b];
        array[b] = temp;
        return array;
    }

    public static void main(String[] args) {
        sort0to2();
    }
}

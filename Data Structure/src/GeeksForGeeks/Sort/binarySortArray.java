package GeeksForGeeks.Sort;

public class binarySortArray
{
    public static void binarySortArray()
    {
        int[] array = {1, 1, 1, 1, 1, 1};
        int temp;

        // Bubble sort
        /*for(int i=0; i<array.length; i++)
        {
            for(int j=0; j<array.length-1-i; j++)
            {
                if(array[j] > array[j+1])
                {
                    temp = array[j];
                    array[j] = array[j+1];
                    array[j+1] = temp;
                }
            }
        }*/

        //another approach
        int left = 0, right = array.length-1;
        while(left < right)
        {
            if(array[left] == 0)
                left++;
            else if(array[right] == 1)
                right--;
            else
            {
                array[left] = 0;
                array[right] = 1;
                left++;
                right--;
            }
        }

        for(int num : array)
            System.out.print(num + "");
    }

    public static void main(String[] args) {
        binarySortArray();
    }
}

package GeeksForGeeks.Array;

public class rotate
{
    public static void rotate(int d)
    {
        int[] array = {7, 3, 9, 1};
        int steps = d % array.length;

        for(int j=steps; j>=1; j--)
        {
            int firstElement = array[0];
            for(int k=0;k<j; k++)
            {
                array[k] = array[k+1];
            }
            for(int i=j; i<array.length-1; i++)
            {
                array[i] = array[i+1];
            }
            array[array.length-1] = firstElement;
        }
        for(int num : array)
        {
            System.out.print(num + " ");
        }
    }

    public static int[] rotateArray(int[] arr, int d) {
        int n = arr.length;
        d = d % n; // Adjust d to be within array length
        int[] rotated = new int[n];

        // Copy the elements from index d to the end
        for (int i = d; i < n; i++) {
            rotated[i - d] = arr[i];
        }

        // Copy the first d elements to the end of the new array
        for (int i = 0; i < d; i++) {
            rotated[n - d + i] = arr[i];
        }
        for(int num : rotated)
        {
            System.out.print(num + " ");
        }
        return rotated;
    }



    public static void main(String[] args) {
        rotate(9);
    }
}

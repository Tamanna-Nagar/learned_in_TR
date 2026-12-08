package GeeksForGeeks.Array;

public class secondLargest {

    public static void SL()
    {
        int max = Integer.MIN_VALUE;
        int SL = Integer.MIN_VALUE;
        int[] arr = {12, 35, 1, 10, 34, 1};

        for(int i=0; i<arr.length; i++)
        {
            if(arr[i] > max)
            {
                SL = max;
                max = arr[i];
            }
            if(arr[i] < max && SL < arr[i]) // else if (num > secondLargest && num != largest)
            {
                SL = arr[i];
            }
        }
        if (SL == Integer.MIN_VALUE) {
            System.out.println("There is no second largest element.");
        } else {
            System.out.println("The second largest element is: " + SL);
        }
    }

    public static void main(String[] args) {
        SL();
    }
}

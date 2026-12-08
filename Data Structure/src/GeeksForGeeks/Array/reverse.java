package GeeksForGeeks.Array;

public class reverse {

    public static void reverse()
    {
        int[] array = {1};
        int temp, i=0, j=array.length-1;

        while(i < array.length/2)
        {
            temp = array[i];
            array[i] = array[j];
            array[j] = temp;
            i++;
            j--;
        }
        for(int num : array)
        {
            System.out.print(num + " ");
        }
    }

    public static void main(String[] args) {
        reverse();
    }
}

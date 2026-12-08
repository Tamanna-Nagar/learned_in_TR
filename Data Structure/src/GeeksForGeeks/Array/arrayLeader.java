package GeeksForGeeks.Array;

public class arrayLeader {

    public static void arrayLeader()
    {
        int[] array = {30, 10, 10, 5};

        boolean flag;
        int k=0;
        int[] answer = new int[array.length];

        for(int i=0; i<array.length; i++)
        {
            flag = false;
            for(int j=i; j<array.length; j++)
            {
                if(array[i] >= array[j])
                {
                    flag = true;
                }
                else
                {
                    flag = false;
                    break;
                }
            }
            if(flag)
            {
                answer[k] = array[i];
                k++;
            }
        }

        for(int num : answer)
        {
            System.out.print(num + " ");
        }
    }
    public static void main(String[] args) {
        arrayLeader();
    }
}

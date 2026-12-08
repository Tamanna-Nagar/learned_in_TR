package GeeksForGeeks.Array;

public class minimumDistance {

    public static int minDistance(int[] arr, int x, int y) {
        int prevX = -1;
        int prevY = -1;
        int minDistance = Integer.MAX_VALUE;

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == x) {
                prevX = i;
                if (prevY != -1) {
                    minDistance = Math.min(minDistance, Math.abs(prevX - prevY));
                }
            } else if (arr[i] == y) {
                prevY = i;
                if (prevX != -1) {
                    minDistance = Math.min(minDistance, Math.abs(prevX - prevY));
                }
            }
        }

        return minDistance == Integer.MAX_VALUE ? -1 : minDistance;
    }

    public static void minimumDistance(int num1, int num2)
    {
        int[] array = {10, 20, 30, 40, 50};
        int startIndex = 0, endIndex = 0, distance = 0, minDistance=Integer.MAX_VALUE;
        boolean flag = false;
        for(int i=0; i< array.length; i++)
        {
            if(array[i] == num1 || array[i] == num2)
            {
                flag = true;
            }
        }

        if(!flag)
        {
            System.out.println(-1);
            return;
        }
        for(int i=0; i<array.length; i++)
        {
            if(flag)
            {
                if(array[i] == num1)
                {
                    startIndex = i;
                }
                if(array[i] == num2) {
                    endIndex = i;
                }
            }
            if(startIndex != 0 || endIndex != 0)
            {
                distance = endIndex - startIndex;
                minDistance = Math.min(minDistance, distance);
            }
        }
        System.out.print(minDistance);
    }
    public static void main(String[] args) {
        minimumDistance(10, 50);
    }
}

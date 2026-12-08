package LeetCode;

public class ContainerWithMostWater
{
    public int maxArea(int[] height)
    {
        int left = 0, right = height.length-1;
        int max = 0;
        while(left < right)
        {
            max = Math.max(max, Math.min(height[left], height[right]) * (right-left));

            if(height[right] > height[left])
            {
                left++;
            }
            else
                right--;
        }
        return max;
    }

    public static void main(String[] args)
    {
        ContainerWithMostWater obj = new ContainerWithMostWater();
        int max = obj.maxArea(new int[]{1,3,2,5,25,24,5});
        System.out.print(max);
    }
}

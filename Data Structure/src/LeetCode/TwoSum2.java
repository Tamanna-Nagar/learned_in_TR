package LeetCode;

public class TwoSum2
{
    public int[] twoSum(int[] numbers, int target)
    {
        int left=0, right=numbers.length-1;
        int[] answer = new int[2];

        while(left < right)
        {
            if(numbers[left] < target)
            {
                answer[0] = left+1;
            }
            else
                left++;

            if(numbers[right] == target - numbers[left])
            {
                answer[1] = right+1;
                break;
            }
            else
                right--;
        }

        if(numbers[left] + numbers[right] == target)
            return answer;
        return new int[]{};
    }

    public static void main(String[] args) {
        TwoSum2 object = new TwoSum2();
        int[] nums = object.twoSum(new int[]{2, 7, 11, 15}, 9);

        for(int i : nums)
        {
            System.out.println(i);
        }
    }
}

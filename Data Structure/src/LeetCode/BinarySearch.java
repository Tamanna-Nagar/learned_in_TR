package LeetCode;

public class BinarySearch
{
    public int search(int[] nums, int target)
    {
        int left = 0, right = nums.length-1;

        while(left <= right)
        {
            int mid = (left + right) / 2;

            if (nums[mid] == target)
                return mid;
            else if (target > nums[mid])
            {
                left = mid + 1;
            }
            else if (target < nums[mid])
            {
                right = mid - 1;
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        BinarySearch  search = new BinarySearch();
        int answer = search.search(new int[]{5}, 5);
        System.out.println(answer);
    }
}

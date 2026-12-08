package Stack;

public class TrappingWater {

    public int trap(int[] height) {
        int total = 0, leftmax = 0, rightmax = 0;
        int left=0, right = height.length-1;

        while(left < right)
        {
            if(height[left] <= height[right])
            {
                if(leftmax > height[left])
                {
                    total += leftmax - height[left];
                }
                else
                {
                    leftmax = height[left];
                }
                left++;
            }
            else
            {
                if(rightmax > height[right])
                {
                    total += rightmax - height[right];
                }
                else {
                    rightmax = height[right];
                }
                right--;
            }
        }
        return total;
    }
    public static void main(String[] args) {
        TrappingWater tw = new TrappingWater();
        int[] arr = {0, 1, 0, 2, 1, 0, 1, 3, 2, 1, 2, 1}; //{4, 5, 2, 10, 8};
        System.out.println("Trapped Water: " + tw.trap(arr));
    }
}

// This approach uses two pointers to traverse the array from both ends towards the center.
// It keeps track of the maximum height seen from both ends and calculates the trapped water at each step.
// The time complexity is O(n) and space complexity is O(1).
// The code is a Java implementation of the Trapping Rain Water problem.
// It calculates the amount of water that can be trapped between the bars represented by the height array.
// how total is calculated?
// The total is calculated by iterating through the height array and checking the maximum height seen from both ends.
// If the current height is less than the maximum height seen from that end, it means water can be trapped.
// The amount of water trapped at that position is the difference between the maximum height and the current height.
// This is added to the total.
// The process continues until the two pointers meet. which is the maximum value.
// The final total is returned as the result.


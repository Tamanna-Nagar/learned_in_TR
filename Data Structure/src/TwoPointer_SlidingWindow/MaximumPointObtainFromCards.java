package TwoPointer_SlidingWindow;

// Problem: Maximum Points Obtain from Cards
// Link: https://leetcode.com/problems/maximum-points-you-can-obtain-from-cards/
// In one step, you can take one card from the beginning or from the end of the row. You have to take exactly k cards.
// here we have lsum and rsum, sum from both side. and only one pointer from r side.
public class MaximumPointObtainFromCards {
    public int maxPoints(int[] nums, int k){
        int sum=0, lsum=0, rsum=0;
        for(int i=0; i<k;i++) // traverse from left side till k value and store the sum. THIS IS THE WINDOW
        {
            lsum = lsum + nums[i];
        }
        sum = lsum; //  now total sum is equal to lsum; THIS IS THE TOTAL OF WINDOW

        int rindex = nums.length-1; // r at last index of array
        for(int i=k-1; i>=0; i--) // here shrink the left window and keep adding the right window > one by one element
        {
            lsum = lsum - nums[i]; // remove the left element from lsum
            rsum = rsum + nums[rindex]; // add the right element to rsum
            rindex--; // decrement the right index

            sum= Math.max(sum, lsum+rsum); // now total sum is equal to lsum+rsum. check max value and assign it to sum.
        }
        return sum;
    }

    public static void main(String[] args) {
        MaximumPointObtainFromCards cards = new MaximumPointObtainFromCards();
        int maxPoint = cards.maxPoints(new int[]{1,2,3,4,5,6,1}, 4);
        System.out.println("Maximum Point: " + maxPoint);
    }
}

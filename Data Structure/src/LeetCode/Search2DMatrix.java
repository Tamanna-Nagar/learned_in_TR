package LeetCode;

public class Search2DMatrix
{
    public boolean searchMatrix(int[][] matrix, int target)
    {
        int row = matrix.length;
        int column = matrix[0].length;
        int left = 0, right = (row * column) - 1;

        while(left <= right)
        {
            int mid = (left + right) / 2;
            int midRow = mid / column;
            int midCol = mid % column;

            if(matrix[midRow][midCol] == target)
                return true;
            else if(matrix[midRow][midCol] > target)
                right = mid - 1;
            else if(matrix[midRow][midCol] < target)
                left = mid + 1;
        }
        return false;
    }
    public static void main(String[] args)
    {
        Search2DMatrix search = new Search2DMatrix();
        int[][] matrix = {{1,3,5,7},{10,11,16,20},{23,30,34,60}};
        boolean answer = search.searchMatrix(matrix, 3);
        System.out.println(answer);
    }
}

package GeeksForGeeks.Array;

public class findInMatrix {

    public static void findInMatrix(int num){
        int[][] matrix = {{6, 23, 21}, {4, 45, 32}, {69, 11, 87}};

        for(int i=0; i<matrix.length; i++)
        {
            for(int j=0; j<matrix[i].length; j++) // Iterate over columns
            {
                if(matrix[i][j] == num)
                    System.out.println("there");
            }
        }
    }

    public static void main(String[] args) {
        findInMatrix(12);
    }
}

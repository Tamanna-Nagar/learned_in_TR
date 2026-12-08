package Basics;

public class sumOfN {
    public int sumOfN(int n){
        int sum=0;
        for(int i=1; i<=n; i++){
            sum = sum + i;
        }
        return sum;
    }

    public int sumOfDigits(int n)
    {
            int sum = 0;
            while( n > 0){
                int digit = n % 10;
                sum = sum + digit;
                n = n / 10;
            }
            return sum;
    }

    public int sumOfMatrix(int[][] matrix){
        int sum = 0;
        for(int i=0; i<matrix.length; i++){
            for(int j=0; j<matrix[i].length; j++){
                sum = sum + matrix[i][j];
            }
        }
        return sum;
    }

    public static void sumOfOddAndEven(int num)
    {
        int sum1 = 0, sum2 = 0;
        while(num > 0){
            if(num % 2 == 0){
                sum1 = sum1 + num;
            }
            else {
                sum2 = sum2 + num;
            }
            num = num - 1;
        }
        System.out.println("Sum of even numbers: " + sum1);
        System.out.println("Sum of odd numbers: " + sum2);
    }
    public static void main(String[] args) {
        sumOfN obj = new sumOfN();
        int n = 5;
        int sum = obj.sumOfN(n);
        System.out.println("The sum of first " + n + " natural numbers is: " + sum);

        int number = 12345;
        int digitSum = obj.sumOfDigits(number);
        System.out.println("The sum of digits in " + number + " is: " + digitSum);

        int[][] matrix = {{1,2,3}, {4,5,6}, {7,8,9}};
        int matrixSum = obj.sumOfMatrix(matrix);
        System.out.println("The sum of all elements in the matrix is: " + matrixSum);

        sumOfOddAndEven(n);

    }
}

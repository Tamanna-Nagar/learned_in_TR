package Recursion;

public class Sum {
    public static void parameterizedSum(int num, int sum)
    {
        if(num<1) {
            System.out.println("Sum of array elements: " + sum);
            return;
        }
        parameterizedSum(num-1, sum + num);
    }

    public static int functionalSum(int num){
        if(num == 0) return 0;
        return num + functionalSum(num-1);
    }

    public static void main(String[] args) {
        parameterizedSum(5, 0);

        int result = functionalSum(7);
        System.out.println("Sum of array elements: " + result);
    }
}

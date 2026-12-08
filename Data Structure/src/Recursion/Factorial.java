package Recursion;

public class Factorial
{
    public static void parameterizedFactorial(int num, int ans)
    {
        if(num < 1) {
            System.out.println("Factorial: " + ans);
            return;
        }
        parameterizedFactorial(num-1, ans*num);
    }

    public static int functionalFactorial(int num){
        if(num == 0)
            return 1;
       return num *  functionalFactorial(num-1);
    }

    public static void main(String[] args) {
        int num = 6;
        parameterizedFactorial(num, 1);

        int result = functionalFactorial(num);
        System.out.println("Functional factorial:" + result);
    }
}

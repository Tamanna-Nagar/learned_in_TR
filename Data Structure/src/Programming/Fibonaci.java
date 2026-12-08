package Programming;

public class Fibonaci {
    public static void fibonaci(int n){
        if(n <= 0)
        {
            System.out.println("Please enter a positive integer greater than 0");
        }
        else {
            System.out.print("Fibonacci Series: " + 0 + "," + 1);
            int a=0, b=1;
            for(int i = 2; i<= n; i++){
                int c = a + b;
                System.out.print("," + c);
                a = b;
                b = c;
            }
        }
    }
    public static void main(String[] args) {
        int n = 0;
        fibonaci(n);
    }
}

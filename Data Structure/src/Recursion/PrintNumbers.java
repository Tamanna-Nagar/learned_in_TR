package Recursion;

public class PrintNumbers {
    public static void printNumbers(int i, int n)
    {
        // Print 0 to N
        if(i > n) return;;
        System.out.println(i);
        printNumbers(i+1, n);
    }

    public static void backwardPrintNumbers(int n)
    {
        // Print N to 0
        if(n < 0) return;
        System.out.println(n);
        backwardPrintNumbers(n-1);
    }

    public static void printBackwardNumbersBT(int i, int n){
        if(i > n) return;
        printBackwardNumbersBT(i+1, n);
        System.out.println(i);
    }

    public static void printForwardNumbersBT(int n){
        if(n < 0) return;
        printForwardNumbersBT(n-1);;
        System.out.println(n);
    }

    public static void main(String[] args) {
        int n = 5; // Change this value to print more numbers
        System.out.println("Forward Printing:");
        printNumbers(0, n);

        System.out.println("Backward Printing:");
        backwardPrintNumbers(n);

        // Example of printing numbers using backtracking
        System.out.println("Backtracking Backward Printing:");
        printBackwardNumbersBT(0, n);

        System.out.println("Backtracking Forward Printing:");
        printForwardNumbersBT(n);
    }
}

package GeeksForGeeks;

import java.util.ArrayList;
import java.util.List;

public class PrintNumberPattern {

    public void printNumberPattern(int n)
    {
        List<Integer> print = new ArrayList<>();
        for(int k=n; k>=1; k--) { // Run a loop from n to 1, current raw r
            for (int i = n; i>=1; i--) { // in every raw print numbers from n to 1
                for (int j = 1; j <= k; j++) { // Each number is printed exactly r times in that row.
                    print.add(i);
                }
            }
            print.add(-1);
        }
        System.out.println(print);
    }

    public static void main(String[] args) {
        PrintNumberPattern pn = new PrintNumberPattern();
        pn.printNumberPattern(3);

        for(int i=0; i<5; i++)
        {
            for(int j=i; j<5; j++)
            {
                System.out.print("*");
            }
            System.out.println();
        }
        for(int i=1; i<=5; i++)
        {
            for(int j=i; j>=1; j--)
            {
                System.out.print("*");
            }
            System.out.println();
        }
        for(int i=1;i<=5;i++)
        {
            for(int j=5; j>i; j--)
            {
                System.out.print(" ");
            }
            for(int k=i; k>=1; k--)
            {
                System.out.print("*");
            }
            System.out.println();
        }
        for(int i=0; i<5; i++)
        {
            for (int k = i; k > 0; k--) {
                System.out.print(" ");
            }
            for (int j = 1; j <=5-i; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }
}


/**
 * Row 1 (r = 3):Count down from 3 to 1.Repeat each number 3 times.Output: 3 3 3 2 2 2 1 1 1
 * Row 2 (r = 2):Count down from 3 to 1.Repeat each number 2 times.Output: 3 3 2 2 1 1
 * Row 3 (r = 1):Count down from 3 to 1.Repeat each number 1 time.
 */
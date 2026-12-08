package Basics;

public class oddEven {

    public static void swap(int a, int b){
        int c = a;
        a = b;
        b = c;
        System.out.println("After swapping: a = " + a + ", b = " + b);
    }

    public static void main(String[] args) {
        int number = 7;

        if(number % 2  == 0){
            System.out.println(number + " is an even number.");
        } else {
            System.out.println(number + " is an odd number.");
        }

        int a = 10, b = 20;
        System.out.println("Before swapping: a = " + a + ", b = " + b);
        swap(a, b);

    }
}

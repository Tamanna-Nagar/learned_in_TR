package Recursion;

public class PrintName {

    public static void printName(String name, int times){
        if(times == 0)
            return; // Base case: stop when times reaches 0
        System.out.println(name);
        printName(name, times-1);
    }

    public static void main(String[] args) {
        String name = "John";
        int times = 1;
        printName(name, times);
    }
}

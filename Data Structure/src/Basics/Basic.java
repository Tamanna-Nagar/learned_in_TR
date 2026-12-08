package Basics;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.StreamSupport;

public class Basic {

    public static void greatestNum(int num1, int num2, int num3)
    {
        int greatest = num1 > num2 && num1 > num3 ? num1 : num2 > num3 ? num2 : num3;
        System.out.println(greatest);
    }

    public static void multiplyArray(int[] num)
    {
        int answer = 1;
        for(int i=0; i<num.length; i++){
            answer = answer * num[i];
        }
        System.out.println("Multiplication of array :" + answer);
    }

    public static void printAlternateNumber(int[] num)
    {
        for(int i=0; i<num.length; i++){
            if(i % 2 == 0){
                System.out.print(num[i] + " ");
            }
        }
    }

    public static void CountDigitsThatDivide(int num)
    {
        List<Integer> divisor = new ArrayList<>();
        int i = 0, number = num;
        while(number > 0){
            int digit = number % 10;
            divisor.add(digit);
            number = number / 10;
            i++;
        }
        System.out.println(divisor);
        int count = 0;
        if(divisor.size() == 0){
            System.out.println("The number is not divisible by any digit");
            return;
        }
        for(int j=0; j<divisor.size(); j++){
            if(num % divisor.get(j) == 0){
                count++;
            }
        }
        System.out.println("The number is divisible by " + count + " digits");
        divisor.stream().mapToInt(Integer::intValue).sum();
    }

    public static void printNumber(int[] array)
    {

    }

    public static void number(int[] array)
    {
        Arrays.sort(array);
        if(array.length % 2 == 0){

        }
        {

        }

        for(int i=0; i<=array.length-1; i++){
        }
    }
    public static void main(String[] args) {
        int num1 = 10, num2 = 15, num3 = 20;
        greatestNum(num1, num2, num3);

        int[] num = {10, 15, 0, 5, 8};
        multiplyArray(num);
        printAlternateNumber(num);
        int number = 23;
        CountDigitsThatDivide(number);
    }
}

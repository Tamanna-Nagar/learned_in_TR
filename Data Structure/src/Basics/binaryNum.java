package Basics;

public class binaryNum {
    public static boolean isBinaryNumber(int num){
        if(num == 0 || num == 1 || num < 0){
            return false;
        }

        //if(num)
        return false;
    }

    public static boolean isBinaryString(String str){
        if(str.isEmpty() || str == null){
            return false;
        }
        for(int i=0 ;i<str.length(); i++){
             if(str.charAt(i) > '1' || str.charAt(i) < '0'){
                 return false;
             }
        }
        return true;
    }

    public static void main(String[] args) {
        int num = 10; // Example number
        System.out.println("The binary representation of " + num + " is: " + isBinaryNumber(num));

        String str = "101015"; // Example string
        System.out.println("Is the string '" + str + "' a binary number? " + isBinaryString(str));
    }
}

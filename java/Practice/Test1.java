package Practice;

import java.util.List;

public class Test1 {
    public static boolean findVowel(String count) {
        count = count.toLowerCase();
        return count.matches(".*[aeiou].*");
    }

    public static boolean isPrime(int num){
        if(num == 1 || num == 0)
        {
            return false;
        }
        if(num == 2){
            return true;
        }
        for(int n=2; n<num/2;n++)
        {
            //System.out.println(num%n);
            if(num%n == 0) {
                return false;
            }
        }
        return true;
    }

    public static boolean checkOddNumbers(List<Integer> list){
        for(int i=0; i<list.size(); i++){
            if(list.get(i) % 2 == 0){
                return false;
            }
        }
        return true;
    }

    public static boolean palindromeString(String str){
        for(int i=0; i<=str.length()-1; i++){
            if(str.charAt(i) != str.charAt(str.length()-i -1)){
                return false;
            }
        }

        return true;
        //return str.equals(new StringBuilder(str).reverse().toString());
    }
    public static void main(String[] args) {
        System.out.println(findVowel("hll"));
        System.out.println(isPrime(15));
        System.out.println(checkOddNumbers(List.of(1,3,8,7,9)));
        System.out.println(palindromeString("madalm"));
    }
}

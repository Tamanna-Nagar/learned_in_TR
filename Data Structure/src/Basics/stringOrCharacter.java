package Basics;

public class stringOrCharacter {

    public static void vowelOrNot(char character){
        if(character == 'a' || character == 'e' || character == 'i' || character == 'o' || character == 'u' ||
                character == 'A' || character == 'E' || character == 'I' || character == 'O' || character == 'U')
        {
            System.out.println("Vowel");
        }
        else
        {
            System.out.println("It's not");
        }
    }


    public static void main(String[] args) {
        char character = '0';
        vowelOrNot(character);

        String str = "Hello";
        System.out.println("The string is: " + str.toUpperCase());
    }
}

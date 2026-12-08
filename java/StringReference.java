public class StringReference {

    public static void main(String[] args) {
        String s1 = "hello"; // literals
        String s2 = "hello";

        System.out.println(s1 == s2);
        System.out.println(s1.equals(s2));

        String s3 = new String("hello"); // Reference object
        System.out.println(s1 == s3); // false
        System.out.println(s1.equals(s3)); // true
    }
}


// here s1 and s2 are literals and both are pointing to the same memory location.
// So, s1 == s2 will return true. check memory/address, As they both pointing to same memory
// s1.equals(s2) will return true. check value inside memory, here they both holds "hello" value so.

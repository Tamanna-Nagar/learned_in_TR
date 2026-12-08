package Exception;

public class CustomException extends Exception{
    CustomException(String s){
        super(s);
    }
    public static void main(String[] args){
        try{
            hello();
        }
        catch(CustomException ce){
            System.out.println(ce);
        }
    }
    public static void hello() throws CustomException {
        if (1 == 1) {
            throw new CustomException("Custom Exception");
        }
    }
}
// It is a user-defined exception. It is created by the user.
// It is similar to compile time / checked exception. But, it is created by the user. It is not created by the JVM.
// You have to handle it by using try-catch block or throws keyword.

package Exception;

public class ExceptionClass{
    public static void main(String[] args) throws ClassNotFoundException { // throws ClassNotFoundException - It is used to throw a checked exception.

        // Unchecked Exception: It is not checked at compile time. Compiler doesn't force you to handle it. It will throw an error at runtime.
        Object val = 0;
        System.out.println((String)val); // It will throw ClassCastException. Because we are trying to convert Integer to String.

        int total = 10/0; // It will throw ArithmeticException. Because we are trying to divide by zero.

        String str = null;
        System.out.println(str.length()); // It will throw NullPointerException. Because we are trying to access the length of null. str has no any reference object

        int[] arr = new int[5];
        System.out.println(arr[6]); // It will throw ArrayIndexOutOfBoundsException. Because we are trying to access the 6th element of an array of size 5.

        String[] strArr = {"A", "B", "C"};
        System.out.println(strArr[5]); // It will throw StringIndexOutOfBoundEception. Because we are trying to access the 5th element of an array of size 3.

        int value = Integer.parseInt("123"); // It will not throw any exception.
        value = Integer.parseInt("abc"); // It will throw NumberFormatException. Because we are trying to convert a string to an integer.

        checkedExceptionMethod(); // It will throw ClassNotFoundException. Because we are trying to throw a checked exception.
    }

    public static void checkedExceptionMethod() throws ClassNotFoundException {
        // Checked Exception: It is checked at compile time. Compiler forces you to handle it.
        // Handle with try-catch block:
        try {
            //try : It is used to write the code that may throw an exception.
            Thread.sleep(1000); // It will throw InterruptedException. Because we are trying to sleep the thread for 1 second.
            throw new InterruptedException(); // It will throw InterruptedException. Because we are trying to throw InterruptedException.
        } catch (InterruptedException e) {
            //catch: It is used to handle the exception.
            e.printStackTrace();
        }

        // Handle with throws keyword:
        throw new ClassNotFoundException(); // It will throw ClassNotFoundException. Because we are trying to throw a checked exception.
    }
}

class handleException{
    public static void main(String[] args) {
        try{
            hello(); // we can't call hello() method directly. Because it is throwing ClassNotFoundException. So, we need to handle it.
        }
        catch(ClassNotFoundException ce){
            // It will catch ClassNotFoundException. Because exception type is matches and it is a subclass of Exception. So, it will catch it.
            ce.printStackTrace();
        }
        /*catch(InterruptedException e){
            // It will not catch InterruptedException. Because exception type is not matches. So, it will not catch it.
            e.printStackTrace();
        }*/
        catch(Exception e){
            // It will catch Exception. Because exception type is matches and it is a subclass of Exception. So, it will catch it.
            e.printStackTrace();
        }
        catch(Throwable e){
            // It will catch Throwable. Because when thrown exception type is not matches and it is a superclass of Exception. So, it will catch it.
            e.printStackTrace();
        }
    }

    public static void hello() throws  ClassNotFoundException{
        // to handle this we can either throw it or catch it. Here we are throwing it.
        // So, we need to handle it in the calling method.
        throw new ClassNotFoundException();
    }
}

// If you have multiple catch blocks, then order of catch blocks is important.
// Because it will check from top to bottom. If it finds the matching catch block, then it will handle it.
// If it doesn't find the matching catch block, then it will throw an error.
// If you have multiple catch blocks, then you can't have a superclass catch block before the subclass catch block. Because it will never reach the subclass catch block.
// If you have multiple catch blocks, then you can have a subclass catch block before the superclass catch block. Because it will reach the subclass catch block first.


class handleParentException{
    public static void main(String[] args) {
        try{
            hello(); // we can't call hello() method directly. Because it is throwing ClassNotFoundException. So, we need to handle it.
        }
        catch(Exception e){

        }
        /*catch (ClassNotFoundException | InterruptedException ce)
        {
            // It will catch ClassNotFoundException. Because exception type is matches and it is a subclass of Exception. So, it will catch it.
            ce.printStackTrace();
        }*/
    }
    public static void hello() throws ClassNotFoundException, InterruptedException{
        if(1==1){
            throw new ClassNotFoundException();
        }
        else{
            throw new InterruptedException();
}
    }
}
/**********************************************************************************************************************************/
//Finally: It is used to execute the code after try-catch block. It will execute whether exception is handled or not.
// It will not execute after the return statement. Because after the return statement, the control will not come back.
// It will execute before the return statement. Because finally block will execute before the return statement.


class main{
    public static void main(String[] args) throws ClassNotFoundException{
        try{
            hello();
            return;
        }
        finally {
            // It will execute whether exception is handled or not. It will execute before the return statement. Because finally block will execute before the return statement. It will not execute after the return statement. Because after the return statement, the control will not come back.
            System.out.println("Hello Finally.");
        }
    }
    public static void hello() throws ClassNotFoundException, ArithmeticException{
        if(1 == 1){
            throw new ClassNotFoundException();
        }
        else {
            throw new ArithmeticException();
        }
    }
}
// Here, ArithmeticException is runtime Exception, so compiler will not force to catch it.

/**********************************************************************************************************************************/
// Rethrow:
class name{
    public static void main(String[] args) throws ClassNotFoundException{
        try{
            hello();
        }
        catch (ClassNotFoundException e){
            throw e;
            // It will rethrow the exception. It will throw ClassNotFoundException. Because we are trying to throw the same exception.
            // Which is equivalent to throw new ClassNotFoundException();
            // So need to handle it in the calling method by using throws keyword.
        }
    }
    public static void hello() throws ClassNotFoundException {
        throw new ClassNotFoundException();
    }
}

// Stack trace: It is a list of method calls from the point where the problem happened to the starting point.
// from where the problem happen till the starting point.
// Exception: It is an event that disrupts the normal flow of the program. WHich is in our control.
// Error: It is an event that disrupts the normal flow of the program. WHich is not in our control.
// Exception Handling: It is a mechanism to handle runtime errors.

// Error:
/*
Error is unchecked. It is not in our control. It is a subclass of Throwable class.
1. OutOfMemoryError : It occurs when JVM runs out of Heap memory.
2. StackOverflowError : It occurs when the stack memory is full.*/

// Exception:
/*
1. Unchecked Exception: It is not checked at compile time. It is a subclass of RuntimeException class.
2. Checked Exception: It is checked at compile time. It is a subclass of Exception class.
TO handle checked exception:
Either you throw it or catch it.
1. Throw: It is used to declare an exception.

2. Catch: It is used to handle an exception.
    Try block: It is used to write the code that may throw an exception.
    Catch block: It is used to handle the exception. It checks the exception type and if it matches, then it will handle it.
    Finally block: It is used to execute the code after try-catch block. It will execute whether exception is handled or not.
*/




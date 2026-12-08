package Interface;

public interface java8 {
    default void method1() {
        System.out.println("Method 1");
    }
}
interface int1 {
    default void method1() {
        System.out.println("Method 2");
    }
}
class class1 implements java8, int1{
    public void method1() {
        java8.super.method1();
    }
}
// here both the interface has same default method. So the class which is implementing both the interface must override the default method.
// default method:
// 1. It is used to add new functionality in the interface.
// Body is required. All the child not need to implement this method.

/************************************************************************************************/
// How to extend interface, that contains default method:
// 2.

interface hello1{
    default void method1() { // this method will also become an abstract method.
        System.out.println("Method 1");
    }
}
interface hello2 extends hello1{
    void method1(); // made abstracted, so any class which is implementing this interface has to provide the implementation of this method.
}
class hello3 implements hello2{
    public void method1() {
        System.out.println("Method 2");
    }
}
// here hello2 is extending hello1, that contains default method. So hello2 must override the default method.

//3.
interface hello4{
    default void method1() {
        System.out.println("Method 1");
    }
}
interface hello5 extends hello4{
    default void method1() {
        hello4.super.method1(); // call parent interface default method. It is not mandatory to call parent interface default method.
        // can provide totally new implementation
        System.out.println("Method 2");
    }
}

/**************************************************************************************************************/
// Static method in interface

// by default it's public method.
// can't override it.

interface hello6{
    static void method1() {
        System.out.println("Method 1");
    }
}
class hello7 implements hello6{
    public static void main(String[] args) {
        hello6.method1();
    }
}

// Java 8 does not provide private method in interface.


/***************************************************************************************************************/
// Functional Interface
// It is an interface that contains only one abstract method.
// It can have any number of default and static methods.
// It can also override the methods of Object class.
// It can be annotated with @FunctionalInterface annotation.
// It can be used to provide the implementation of lambda expression.

// It is not mandatory to use @FunctionalInterface annotation. It is used to ensure that the interface has only one abstract method.
// Functional Interface
interface hello9{
    void method1();
}

// If we try to declare more than one abstract method inside the interface, it will throw a compiler error.
@FunctionalInterface // restrict the interface to have only one abstract method.
interface hello8{
    void method1();
}

// Types of Functional Interface:
//Consumer: It represents an operation that accepts a single input argument and returns no result.
@FunctionalInterface
interface Consumer<T>{
    void accept(T t);
}
class implementConsumer{
    public static void main(String[] args) {
        Consumer<Integer> con = (Integer i) ->{
            int total = 0;
            total += i;
            System.out.println(total);
        };
        con.accept(10);
    }
}

// Supplier: It represents a supplier of results.
@FunctionalInterface
interface Supplier<T>{
    T get();
}
class implementSupplier{
    public static void main(String[] args) {
        Supplier<String> sup = () -> {
            return "Hello World";
        };
        System.out.println(sup.get());
    }
}

// Function: It represents a function that accepts one argument and produces a result.
@FunctionalInterface
interface Function<T,R>{
    T apply(R r);
}
class implementFunction{
    public static void main(String[] args) {
        Function<Integer, String> fun = (String s) -> {
            return s.codePointBefore(3);
        };
        System.out.println(fun.apply("Tamanna"));
    }
}

// Predicate: It represents a predicate (boolean-valued function) of one argument.
@FunctionalInterface
interface Predicate<T>{
    boolean test(T t);
}
class implementPredicate{
    public static void main(String[] args) {
        Predicate<String> pre = (String str) -> {
            return str.startsWith("t");
        };
        System.out.println(pre.test("tamanna"));
    }
}

/***********************************************************************************************************************/
// Functional interface extending non-functional interface:
// It will throw an error if parent interface has abstract method and child interface also has abstract method.
// It will not throw an error if any how functional interface has only one abstract method.

// Non-functional interface extending functional interface:
// It will work fine because here parent functional interface has only one abstract method. And child non-functional interface can have any number of abstract method.

// Functional interface extending functional interface:
// It will throw an error if parent interface and child interface has different abstract method.
// It will work fine if parent and child both have same abstract method.

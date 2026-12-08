package classes;

class Print{
    Object value;
    public void setValue(Object value) {
        this.value = value;
    }
    public Object getValue() {
        return value;
    }
}

class Show<T>{
    T value;
    // T value = 10; // this will give compile time error, as we have not defined the type of value.

    public void setValue(T value) {
        this.value = value;
    }
    public T getValue() {
        return value;
    }
}

class nonGeneric extends Show<String>{
    // can be declared as Show<Integer>, Show<String>
    // Show
    // but can't extend as Show<T>
}

// Raw Type
class genericSubClass<T> extends Show{
    // can declare as Show<Integer> or Show<String>....
    // can be declared as genericSubClass<P>, Show<T>
    // can extend as Show
}


// Upper Bound
// Number is upper bound of T. Number and all the classes that extends Number can be used as type of T(child of Number).
class upperBound<T extends Number>{
    T value;
    public T getValue() {
        return value;
    }
    public void setValue(T value) {
        this.value = value;
    }
}


//MultiBound
interface interface1{
    void show();
}
class MultiBoundClass extends Print implements interface1{
    public void show() {
        System.out.println("Show");
    }
}
class MultiBound<T extends Print & interface1>{
// T must be a child of Print class and also implement interface1
}

public class Generic {
    public static void main(String[] args) {
        Print p = new Print();
        p.setValue(10);
        int val = (int)p.getValue(); // need to typecast to int for getting the value.

        Show<Integer> s = new Show<>();
        s.setValue(20);
        //s.setValue("Hello"); // this will give compile time error, as we have defined the type of value as Integer.
        val = s.getValue(); // no need to typecast, as we have used generic class.

        nonGeneric ng = new nonGeneric();
        //ng.setValue(10); // this will give compile time error, as we have defined the type of value as String.
        ng.setValue("Hello");
        System.out.println(ng.getValue());

        // Raw Type::
        // Internally it passes Object as parameterized type.
        // genericSubClass<Object> gs = new genericSubClass<>();
        genericSubClass gs = new genericSubClass(); // Declared as Raw Type, not defining Type parameter
        gs.setValue(30);
        System.out.println(gs.getValue());

        // Upper Bound
        upperBound<Integer> ub = new upperBound<>();
        //upperBound<String> ub1 = new upperBound<>(); // this will give compile time error, as we have defined the type of value as Number.

        //Multibound
        //MultiBound<Integer> mb = new MultiBound<>(); // this will give compile time error, as T must be a child of Print class and also implement interface1
        MultiBound<MultiBoundClass> mb = new MultiBound<>(); // It satisfies all the conditions of T type.
    }
}


// When we use Object class, which cis parent of all, and can accept any object and reference.
// But we need to typecast, so to overcome this we can use Generic class.
// Generic class is a class that can work with any type of data.
// We can create a generic class with a type parameter.
// A type parameter is a placeholder for a type (like T).
// The type parameter can be used to declare the return type of a method and to act as a placeholder for the types of the arguments passed to the methods, constructors, and interfaces.
// <T> can be any non-primitive type.
// can be used with class, interface, method, abstract class.


// Bounded Generic Type:
// We can restrict the type of objects that can be passed to a generic class by using bounded type parameters.
// We can use extends keyword to specify the upper bound of the type.
// We can use multiple bounds by separating them with an ampersand (&).
// We can use bounded type parameters in generic methods as well.
// We can use bounded type parameters in generic classes as well.




// Type Erasure:
// when the bytecode is generated, the type parameter is replaced by Object.
// The type parameter is used only at compile time to perform type checking.
// The type parameter is not available at runtime.
// The type parameter is replaced by Object in the bytecode.



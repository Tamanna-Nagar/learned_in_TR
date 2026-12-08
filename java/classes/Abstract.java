package classes;

public abstract class Abstract { // abstract class can be public or package-private
    public abstract void method1();
}

abstract class Abstract2 extends Abstract { // abstract class can extends another abstract class
    public abstract void method2();

    public void method3() {
        System.out.println("method3");
    }
}

class AbstractNew extends Abstract2{ // concrete class must implement the abstract method of all the super abstract class

    @Override
    public void method1() {

    }

    @Override
    public void method2() {

    }

    public static void main(String[] args) {
        AbstractNew abstractNew = new AbstractNew();

        Abstract abstract1 = new AbstractNew(); // can store reference of subclass in reference of abstract class
        //Abstract abstract = new Abstract()  // cannot instantiate abstract class
    }
}

// abstract class is a class that has a body, but it may have abstract methods.
// It cannot be instantiated.
// It can have fields, methods, constructors, and so on.
// It can also implement interfaces, inherit from other classes, and so on.
// It can have abstract methods, which are methods that are declared without an implementation. The implementation is provided by the subclass that extends the abstract class. The subclass must provide an implementation for all the abstract methods of the abstract class. The subclass can also override the non-abstract methods of the abstract class.
// Subclass can be abstract and not need to implement all the methods of the abstract class. It can define other abstarct methods and leave the implementation to the subclass that extends it.
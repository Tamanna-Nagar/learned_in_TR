package classes;

class OuterClass{
    int instanceVariable = 10;
    static int staticVariable = 20;

    /********************************************************************************************************************/
    /** 1. STATIC NESTED CLASS*/
    // Nested class can be private, protected, public, default just like static method, variable.
    static class NestedClass{
        public void display(){
            System.out.println("Static Nested Class:"+ staticVariable); // instanceVariable cannot be accessed here.
        }
        public static void show(){
            System.out.println("Static Nested Class:"+ staticVariable); // instanceVariable cannot be accessed here.
        }
    }

    private static class PrivateNestedClass{
        public void display(){
            System.out.println("Static Nested Class:"+ staticVariable); // instanceVariable cannot be accessed here.
        }
        public static void main(String[] args) {
            PrivateNestedClass nested = new PrivateNestedClass();
            nested.display();
            System.out.println("Static Nested Class:"+ staticVariable); // instanceVariable cannot be accessed here.
        }
    }
    public void callPrivateClassMethod() {
        PrivateNestedClass nested = new PrivateNestedClass();
        nested.display();
    }

    /********************************************************************************************************************/

    /** 2. INNER CLASS OR NON STATIC NESTED CLASS OR 2a MEMBER INNER CLASS*/
    // Inner class can be private, protected, public, default just like instance method, variable.
    class InnerClass{
        public void display(){
            System.out.println("Inner Class:"+ instanceVariable + staticVariable); // staticVariable can be accessed here.
        }
    }

    /********************************************************************************************************************/

    /** 2b. LOCAL INNER CLASS*/
    // Local inner class can be initiated inside a particular block only.
    // As soon as the block ends, the object of local inner class also gets destroyed. So no point of different access modifiers. It can be only package-private.
    public void localInnerClass() {
        int methodVariable = 20;

        class LocalInnerClass {
            int methodInnerClassVariable = 60;
            public void display() {
                System.out.println("Local Inner Class:" + instanceVariable + staticVariable + methodVariable + methodInnerClassVariable); // staticVariable can be accessed here.
            }
        }
        LocalInnerClass localInnerClass = new LocalInnerClass();
        localInnerClass.display();
    }
}

/** 2C. ANONYMOUS CLASS*/
abstract class AbstractClass{
    abstract void display();
}



public class Nested {
    public static void main(String[] args) {
        /** 1. STATIC NESTED CLASS*/
        //NestedClass.display(); // NestedClass is static, so just like static method, variable...class also can be accessed using Outer class directly.
        OuterClass.NestedClass nested = new OuterClass.NestedClass();
        nested.display();
        OuterClass.NestedClass.show(); // static method can be accessed directly.
        OuterClass outer = new OuterClass();
        outer.callPrivateClassMethod();
        //PrivateNestedClass privateNested = new PrivateNestedClass(); // private nested class cannot be accessed outside the class.
        //OuterClass.PrivateNestedClass privateNested = new OuterClass.PrivateNestedClass(); // private nested class cannot be accessed outside the class.
        //privateNested.display();

        /** 2. INNER CLASS OR NON STATIC NESTED CLASS OR 2a MEMBER INNER CLASS*/
        OuterClass outerClass = new OuterClass();
        OuterClass.InnerClass inner = outerClass.new InnerClass();
        inner.display();

        /** 2b. LOCAL INNER CLASS*/
        outerClass.localInnerClass(); // this method will create a local inner class object and call display method.

        /** 2c. ANONYMOUS CLASS*/
        // Anonymous class is a class without a name. It is used to override the method of a class or interface.
        // Here subclass is created without a name, which is decided by the compiler.
        // creates an object of subclass and assign its reference to object "abstractClass".

        // behind the scene what happens is:
        // compiler internally create a subclass that extends AbstractClass and provide the implementation of the display method.
        // this anonymous class is create an object of subclass and assign its reference to parent class object "abstractClass".
        AbstractClass abstractClass = new AbstractClass() {
            @Override
            void display() {
                System.out.println("Anonymous Class");
            }
        };
        abstractClass.display();
    }
}


// Two types:
public class Variables {
    byte aByte; // default value is 0
    int anInt; // default value is 0
    short aShort; // default value is 0
    long aLong; // default value is 0
    float aFloat; // default value is 0.0
    double aDouble; // default value is 0.0
    char aChar; // default value is '\u0000'
    boolean aBoolean; // default value is false
    String aString; // default value is null
    Variables v; // default value is null

    int memberVariable = 10; // instance variable
    static int memberVariableStatic; // static variable / class variable

    public static final int CONSTANT_VARIABLE = 10; // constant variable
    public final int hello = 5; // ??


    // Parameterized Constructor
    Variables(int a) // constructor parameter
    {}
    public void method(int a, int b ) // method parameter
    {
       // local variables : which you define inside a method, if block, loop etc. Scope present inside the block only.
        // when this method is ended, local variables are no more of use.
        float f = 0.3f;
        float f1 = 0.1f;
        float f2 = f - f1;
        System.out.println(f2); // 0.20000002 (not 0.2) due to floating point precision

        memberVariableStatic = 30; // static variable can be accessed using this keyword
        System.out.println(memberVariableStatic); // 30
    }

    public static void main(String[] args) {
        Variables v = new Variables(5); // passed constructor parameter
        Variables v1 = new Variables(5);
        v.method(5,8); // passed method parameter
        v.memberVariableStatic = 20; // static variable can be accessed using class name
        System.out.println(v.memberVariableStatic);
        v1.memberVariableStatic = 10; // static variable can be accessed using class name
        System.out.println(v1.memberVariableStatic);
        Variables.memberVariableStatic = 0;
        System.out.println(Variables.memberVariableStatic);
    }
}

// default value is only assigned to member variables, not local variables(inside method, if block etc).
// local variables must be initialized before using them.
// when you are very particular about decimal precision, use BigInt class instead of float or double. Never use float or double for monetary calculations or in industry.
// every object will have own copy of member variables but only one copy of static variables.

/* Static Variables */
// static variables are the class object they are not shared among the objects of the class.
// can access it, using className or object reference, or directly .
// static variables are also called as class variables.
// static variables are initialized only once, at the start of the execution.
// static variables are initialized first, before the initialization of any instance variables, constructors.
// static variables are initialized first, before the class is loaded, object is created, static block is executed and main method called.
//
// static variables are used for the following reasons:
// 1. If you have a value that is independent of objects, then it is best to declare the variable as static.
// 2. If you want to share the value of a variable among all objects, then declare the variable as static.
// 3. If you want to access the variable without creating an object, or using the class Name, then declare the variable as static.
// 5. If you want to store the common data of all objects, then declare the variable as static.
// 12. If you want to store the data that is not going to be changed frequently and is common for all objects and is independent of objects, then declare the variable as static.

// static variables are used to refer the common property of all objects (which is not unique for each object), for example, company name of employees, college name of students, etc.

/** Constant Variables **/
// Constants are variables that are declared as public, static, and final.
// Constants are used to store the data that is not going to be changed.
// Constants are used to store the data that is common for all objects and independent of objects.
// Objects can read only, they can't change it's value. It is fixed.




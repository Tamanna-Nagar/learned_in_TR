package Methods;

import Inheritance.Parent;

public class Employee extends Parent {
    public int car;
    public static int wheel;
    public int sum(int val1, int val2)
    {
        this.car = 10;
        return val1 + val2;
    }

    public void add(int ...variable)
    {
        // varArg work as a list
        int total = 0;
        for(int var : variable)
        {
            var = total + var;
        }
        method();
    }

    // same method is declare in parent class.
   // @Override : can't override static method. It is not a good practice to override static method.
    public static void staticMethod1(){
        System.out.println("Parent static method");
    }

    // Where do not modify the state, properties of the object-class, use static method. Where only work on the input parameters, use static method.
    public static void speed()
    {
        //this.car = 10; // this keyword is used to refer the current object
        wheel = 40;
        int a = 10, b=50;
        int total = a + b;
        System.out.println( total);
    }

    // method declaration
    public static void main(String[] args) {
        Employee e = new Employee();
        int result = e.sum(10, 20); // method call
        System.out.println(result); // 30
        e.method(); // protected method of Parent class..can be called from inside package or from subclasses in outside package
        e.add(10,20,30,40,50); // 150
        e.add(10,20);
        e.staticMethod1(); // Parent static method
        // Static overrided method calling using className. This is not dynamic binding.
        Parent.staticMethod1(); // Parent static method
        Employee.staticMethod1(); // Parent static method
    }
}

// methods : it's collection of instruction that perform certain task
// method declaration : access_specifier return_type method_name(parameters) throws exception { // method body }
// method definition : access_specifier return_type method_name(parameters) { // method body }
// method call : method_name(parameters)
// used to bring the code reusability and code readability in the program

// Package : package is a group of similar types of classes, interfaces and sub-packages. It provides access protection and namespace management.
// Protected method can be called from package

/** overloaded moethod **/
// If a child class object is used, then it will first check the child class for the method. If it is not found, then it will check the parent class for the method.
// If a parent class reference is used to refer to a child class object, then the type of the reference will be a parent class type. Therefore, it can only access the methods and members of the parent class.

/** static method **/
// If a static method is present in both the parent and child classes, then the method in the parent class is called. It is because the static method is bound with the class, not with the object.
// Static method are common for all objects of the class. It is not overridden. It is hidden in the subclass. It is called using the class name.
// It is associated with the class, not with the object. It is called using the class name.
// Can't @override, because overridden method invokes at runtime based on your object holds the reference of parent or child. Static method is associated with the class, it's compile time.  not with the object. It is called using the class name.
// Without annotation , it is possible to overrride method. and call the method using direct className. But in that case it won't be dynamic binding cause here doesn't have to decided runtime which method to call. Both method will be called separately.
// It will be decided at compile time. So, it is not a good practice to override static method. It is not a good practice to call static method using object reference. It should be called using class name.

/** final method **/

/** abstract method **/

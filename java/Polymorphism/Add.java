package Polymorphism;

public class Add extends Sum{
    public int add(int a, int b){
        return a + b;
    }

    public static void main(String[] args) {
        Add add = new Add();
        System.out.println(add.add(10, 20)); // call the child class method

        Sum sum = new Sum();
        System.out.println(sum.add(10, 20)); // call the parent class method

        Sum sum1 = new Add(); // parent class reference and child class object
        System.out.println(sum1.add(10, 20)); // call the child class method

        // Add add1 = new Sum(); // child class reference and parent class object : throw a compile time error
    }
}

// In the above example, the add method is overridden based on the number of parameters and the type of parameters.
// method overriding is also called runtime polymorphism
// method overriding is a feature that allows a subclass or child class to provide a specific implementation of a method that is already provided by one of its super-classes or parent classes.
// When a method in a subclass has the same name, same parameters or signature and same return type as a method in its super-class, then the method in the subclass is said to override the method in the super-class.

/** overloaded moethod **/
// If a child class object is used, then it will first check the child class for the method. If it is not found, then it will check the parent class for the method.
// If a parent class reference is used to refer to a child class object, then the type of the reference will be a parent class type. Therefore, it can only access the methods and members of the parent class.

/** static method **/
// If a static method is present in both the parent and child classes, then the method in the parent class is called. It is because the static method is bound with the class, not with the object.
// Static method are common for all objects of the class. It is not overridden. It is hidden in the subclass. It is called using the class name.
// It is associated with the class, not with the object. It is called using the class name.

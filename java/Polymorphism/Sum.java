package Polymorphism;

public class Sum
{
    int a;
    int b;

    //public float add(int a, int b) {} : throw a compile time error. doesn't work on return type only.

    public int add(int a, int b)
    {
        return a + b;
    }

    public String add(String a, String b) {
        return a + b;
    }

    public int add(int x, int y, int z)
    {
        return x + y + z;
    }

    public String add(int x, String y)
    {
        return x + y;
    }

    public static void main(String[] args) {
        Sum sum = new Sum();
        System.out.println(sum.add(10, 20));
        System.out.println(sum.add(10, 20, 30));
        System.out.println(sum.add("Hello", "World"));
        System.out.println(sum.add(10, "World"));
    }
}

// based on parameter type, parameter count, the method is overloaded
// Instead of defining two methods that should do the same thing, it is better to overload one.
// In the above example, the add method is overloaded based on the number of parameters and the type of parameters.
// method overloading is also called compile-time polymorphism
// method overloading is a feature that allows a class to have more than one method having the same name, if their argument lists are different.
// It is similar to constructor overloading in Java, that allows a class to have more than one constructor having different argument lists.
// Method overloading is used to add more to the behavior of methods and there is no need to create a new method name.
// The return type of a function has no effect on function overloading, therefore the same function signature with different return type will not be overloaded. Example: if there are two functions: int sum() and float sum(), these two will generate a compile-time error as function overloading is not possible here as it will get confused which method to call.

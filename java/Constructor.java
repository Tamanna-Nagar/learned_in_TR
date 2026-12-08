public class Constructor
{
    int a;
    String name;

    // no arg constructor
    Constructor()
    {
        this(5); // chaining: calling parameterized constructor
        System.out.println("No Argument Parent Constructor");
    }

    // parameterized constructor
    Constructor(int a)
    {
        this(a,"Tamanna"); // chaining: calling parameterized constructor
        System.out.println("Parent Parameterized Constructor");
    }

    Constructor(int a, String name)
    {
        this.a = a;
        this.name = name;
    }

    public static void main(String[] args) {
        Constructor c = new Constructor(5); // passed constructor parameter
   }
}

// Constructor is a block of code that initializes the newly created object. A constructor resembles an instance method in java but it’s not a method as it doesn’t have a return type. In short constructor and method are different in java. A constructor has the same name as the class and looks like this in a java code.
// Constructor initializes the member variable with the default values if not provided by the user.
// If user provides the parameterized constructor then default constructor will not be provided by the compiler. When user create an object without passing any argument, in that case default constructor will not be called and it will throw an error.
// Method's default return type is void, and we have to explicitly define the return type.. So we can differentiate it from constructor.
// constructor cannot be final, abstract, static and synchronized.
// why?
// final : because constructor is used to initialize the object, if it is final then we can't inherit the class and can't create the object.
// abstract : because constructor is used to initialize the object, if it is abstract then we can't create the object.
// static : because constructor is used to initialize the object, if it is static then it will be called without creating the object.
// synchronized : because constructor is used to initialize the object, if it is synchronized then it will be called by only one thread at a time.

// construction overload : constructor overloading is a concept of having more than one constructor with different parameters list, in such a way so that each constructor performs a different task.
// private constructor : private constructor is used if we do not want to allow the user to create the object of the class outside the class. It is used in singleton design pattern.
// chaining: calling one constructor from another constructor is known as constructor chaining. It can be done by this() keyword. It has to be the first statement in the constructor.
// super : will call automatically from child class constructor. If we want to call parent class constructor from child class constructor then we can use super keyword. It has to be the first statement in the constructor.
// and by default super() will be called from all the constructors. If we don't provide super() then compiler will provide it by default.
// For parameterized constructor, super keyword should be the first statement in the constructor.

/** Default **/
// default constructor is the implicit constructor provided by java. It is provided by the compiler if the user doesn't define any constructor.
// default constructor is used to provide the default values to the object like 0, null etc., at the time of object creation.
// Check class file, using javac -d . Constructor.java and then use javap -c Constructor.class

/** No argument Constructor **/
// User defined no argument constructor.
// default constructor will not be provided by the compiler.
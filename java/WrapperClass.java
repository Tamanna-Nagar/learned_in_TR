public class WrapperClass {
    int a = 10;
    Integer a1 = a; // autoboxing: converting primitive to wrapper, now compiler will write Integer.valueOf(a) internally
    Integer a2 = new Integer(a); // boxing: converting primitive to wrapper
    int a3 = a1; // unboxing: converting wrapper to primitive, now compiler will write a1.intValue() internally
}

// Wrapper class in Java provides the mechanism to convert primitive into object and object into primitive.
// Since J2SE 5.0, autoboxing and unboxing feature convert primitive into object and object into primitive automatically.
// The automatic conversion of primitive into object is known as autoboxing and vice-versa unboxing.
// We have 8 reference types for 8 primitives in Java: byte, short, int, long, char, float, double, and boolean.

/*** why we need? :***/
//To convert primitive data types into objects, we use wrapper classes. For example, converting int to Integer class.
// 1. Reference type capabilities:
// 1. If you pass object, and change it's properties ultimately it will change in memory itself. because object referes to the actual object in the memory. This advantage is not in Primitive, so we have wrapper class of primitives.
// 1. Primitves stores in stack, which is pass by value. Passing values to the methods, will not change the actual values. Object stores in heap, which pass by reference.
// 2. Collections can only work on objects(reference data types).

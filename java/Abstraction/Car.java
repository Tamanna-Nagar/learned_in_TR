package Abstraction;

public interface Car
{
    public void applyBreak();
    public void increaseSpeed();
    public void changeGear();
}

// Interface is a reference type in Java, similar to a class, that can contain only constants, method signatures, default methods, static methods, and nested types.
// Method bodies exist only for default methods and static methods.
// Interfaces cannot be instantiated—they can only be implemented by classes or extended by other interfaces.
// The interface in Java is a mechanism to achieve abstraction. There can be only abstract methods in the Java interface, not method body.
// It is used to achieve abstraction and multiple inheritance in Java.
// 	It hides the internal implementation and shows only essential functionality to users.
// 	It can be achieved through Interface and Abstract class.
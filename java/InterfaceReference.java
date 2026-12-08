interface InterfaceRef {
    void show();
}

public class InterfaceReference implements InterfaceRef{
    @Override
    public void show()
    {
        System.out.println("Hello");
    }

    public static void main(String[] args) {
        InterfaceRef i = new InterfaceReference(); // Interface is a reference type in Java. It can hold reference of any class which implements it.
        i.show();

        InterfaceReference ref = new InterfaceReference();
        ref.show();

        // InterfaceRef ref = new InterfaceRef(); // Can't create an object of interface.
        //InterfaceReference ref = new InterfaceRef(); // Class object cannot hold the reference of interface or it's parent class.
    }
}

// Can't create an object of interface.
// Interface is a reference type in Java. It can hold reference of any class which implements it.
// Parent class or Interface object can hold the reference of child class or implementing class object but vise versa is not possible.


public class ClassReference {
    int var = 10;

    public static void modify(ClassReference obj) // obj is the reference which holds the address of the object(actual memory) of NonPrimitive class.
    {
        obj.var = 30;
    }
    public static void main(String[] args) {
        ClassReference pm = new ClassReference(); // new:-Created new object..memory is stored for the object. pm is the reference which holds the address of the object(actual memory) of NonPrimitive class.
        modify(pm);
        System.out.println(pm.var); // 30
    }
}

// Here pm is the holds the reference which holds the address of the object(actual memory) of NonPrimitive class.
// Memory reference hold into the pm object.
// Everything is reference while using in objects. Passing , modifying, returning etc. is using reference.
// If you pass object, and change it's properties ultimately it will change in memory itself. because object referes to the actual object in the memory.

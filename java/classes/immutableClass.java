package classes;

import java.util.ArrayList;
import java.util.List;

final public class immutableClass {
    private final String name;
    private final List<Object> arrayList;
    //final list: stats that you can point to the one list only, you can't change it to other list object.
    //final list: you can't change the reference of the list, but you can change the elements of the list.
    // so always make sure that you return the copy of the list, not the actual list. So that the actual list is not modified.

    public immutableClass(String name, List<Object> arrayList){
        this.name = name;
        this.arrayList = arrayList;
    }

    public String getName(){
        return name;
    }
    public List<Object> getArrayList(){
        // so always make sure that you return the copy of the list, not the actual list. So that the actual list is not modified.
        return new ArrayList<>(arrayList);
    }
}
class mainClass{
    public static void main(String[] args) {
        List<Object> list = new ArrayList<>();
        list.add("A");
        list.add("B");
        immutableClass ic = new immutableClass("Immutable Class", list);
        System.out.println(ic.getName());
        //ic.name = "New Immutable Class"; // error: cannot assign a value to final variable name
        System.out.println(ic.getArrayList());
        list.add("D");
        System.out.println(ic.getArrayList());
    }
}

// state of the object cannot be modified once it is created.
// no subclass is aloowed
// If you want to modify the state of the object, then you have to create a new object.
// If you want to create an immutable class, then you have to follow the following steps:
// 1. Declare the class as final so
// 2. Declare the variables as private so that direct access is not allowed.
// 3. Don't provide setter methods for variables.
// 4. Make all mutable fields final so that it's value can be assigned only once.
// 5. Initialize all the fields via a constructor performing a deep copy.
// 6. Perform cloning of objects in the getter methods to return a copy rather than returning the actual object reference.
// 7. If the instance fields include references to mutable objects, don't allow those objects to be changed:
//    a. Don't provide methods that modify the mutable objects.
//    b. Don't share references to the mutable objects. Never store references to external, mutable objects passed to the constructor;
//       if necessary, create copies, and store references to the copies.
// 8. Make the class final so that it cannot be extended.
// 9. If the class has any mutable fields, then ensure that clients of the class cannot obtain references to these fields.
//    Never initialize mutable fields to the values provided by the clients.
// 10. Make the constructor private and provide a public static factory method to create an instance.
// 11. If the class is serializable, then it should implement Serializable interface.
// 12. If the class is cloneable, then it should override the clone method.
// 13. If the class is comparable, then it should override the compareTo method.
// 14. If the class needs to be comparable, then it should override the equals and hashcode method.
// 15. If the class has any static fields, then they should be final.
// 20. If the class has any static fields, then they should be initialized in a static block in the same class in which they are declared in the same order in which they are declared.

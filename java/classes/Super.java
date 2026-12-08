package classes;

public class Super {
    public static void main(String[] args) {
        Super super1 = new Super();
        Object one = new Super(); // can store reference of subclass in reference of Object class

        System.out.println(super1.toString());
        System.out.println(super1.hashCode());
        System.out.println(one.getClass()); // from which class the object is created
        System.out.println(super1.equals(super1));
    }
}

// Object class is parent of all the classes in java. It is the root class of the class hierarchy.
// It is a superclass of all the classes in Java. It is the topmost class of Java.
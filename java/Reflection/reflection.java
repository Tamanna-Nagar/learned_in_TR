package Reflection;

import java.lang.reflect.*;

class Bird{
    public String name;
    private boolean canSwim;

    public boolean isCanSwim(){
        return canSwim;
    }

    private String getName(){
        return name;
    }

    public Bird() {
        System.out.println("Bird class constructor");
    }
}

class Eagle{
    private Eagle(){
        System.out.println("Eagle class private constructor");
    }
    public boolean canFly(){
        return true;
    }
}

public class reflection {
    public static void main(String[] args) throws ClassNotFoundException, InstantiationException, IllegalAccessException, InvocationTargetException, NoSuchMethodException, NoSuchFieldException {
        // To reflect the BIrd class: Getting the class object of Bird class
        // Get and object of CLASS which JVM has created for Bird class.
        // these object has all the metadata information of the Bird class.
        Bird b = new Bird();
        Class c1 = Bird.class;
        Class c2 = Class.forName("Reflection.Bird");
        Class c3 = b.getClass();

        System.out.println(c1.getName()); // return the name of the class with package name. Ex. Reflection.Bird
        System.out.println(c1.getModifiers()); // return the modifier of the class. Ex. 0
        System.out.println(c1.getSuperclass()); // return the super class of the class. Ex. class java.lang.Object
        System.out.println(Modifier.toString(c1.getModifiers())); // return the modifier of the class in string format. Ex. public

        // Reflection of methods: inside java.lang.Class class, there is a method getMethods() which return the array of all public methods of the class and super class OBJECT.
        // Method : inside java.lang.reflect package, there is a class Method which has many methods to get the metadata of the method.
        Method[] methods = c2.getMethods(); // return the array of all public methods of the class and super class OBJECT.
        for(Method m : methods){
            System.out.println(m.getName()); // return the name of the method.
            System.out.println(Modifier.toString(m.getModifiers())); // return the modifier of the method in string format.
            System.out.println(m.getReturnType()); // return the return type of the method.
            System.out.println(m.getParameterCount()); // return the number of parameters of the method.
            System.out.println("******************");
        }

        // Reflection of all public and private methods of class:
        methods = c3.getDeclaredMethods(); // return the array of all public and private methods of the bird class only. Not of super class.
        for (Method m : methods) {
            System.out.println(m.getName());
            System.out.println(Modifier.toString(m.getModifiers()));
            System.out.println(m.getReturnType());
            System.out.println(m.getParameterCount());
            System.out.println("++++++++++++++++++++++++++");
        }

        // Invoke method using reflection:
        //Internally call the constructor of the Bird class and create the object of Bird class.
        Object birdObject = c3.newInstance(); // create the object of Bird class.
        Method m = c3.getMethod("isCanSwim");
        m.invoke(birdObject); // invoke the method of the Bird class.

        // invoke private method using reflection:
        // Disadvantage: there is no control over the methods. Anyone can call the private method.
        //m = c3.getMethod("getName");
        m.setAccessible(true);
        m.invoke(birdObject);


        // Reflection of fields: inside java.lang.Class class, there is a method getFields() which return the array of all public fields of the class and super class OBJECT.
        // Field : inside java.lang.reflect package, there is a class Field which has many methods to get the metadata of the field.
        Field[] fields = c3.getFields(); // return the array of all public fields of the bird class and super class OBJECT.
        for(Field f : fields) {
            System.out.println(f.getName()); // return the name of the field.
            System.out.println(Modifier.toString(f.getModifiers())); // return the modifier of the field in string format.
            System.out.println(f.getType()); // return the type of the field.
            System.out.println("******************");
        }

        // Reflection of all public and private fields of class:
        fields = c3.getDeclaredFields(); // return the array of all public and private fields of the bird class only. Not of super class.
        for (Field f : fields) {
            System.out.println(f.getName());
            System.out.println(Modifier.toString(f.getModifiers()));
            System.out.println(f.getType());
            System.out.println("++++++++++++++++++++++++++");
        }

        // Setting the value of the public field using reflection:
        Field f = c3.getDeclaredField("name");
        f.set(b, "Parrot"); // set the value of the field.
        System.out.println("Name of bird: "+ f.get(b)); // get the value of the field.
        System.out.println(b.name);

        // Setting the value of the private field using reflection:
        // Disadvantage: there is no control over the fields. Anyone can change the value of the field.
        f = c3.getDeclaredField("canSwim");
        f.setAccessible(true); // to access the private field.
        f.set(b, true); // set the value of the field.
        System.out.println("Can bird swim: "+ f.get(b)); // get the value of the field.
        System.out.println(b.isCanSwim());

        // Reflection of constructors: inside java.lang.Class class, there is a method getConstructors() which return the array of all public constructors of the class.
        // Constructor : inside java.lang.reflect package, there is a class Constructor
        // which has many methods to get the metadata of the constructor.
        Constructor[] constructors = c3.getConstructors(); // return the array of all public constructors of the bird class.
        for(Constructor con : constructors) {
            System.out.println("----------------Constructors-------------------");
            System.out.println(con.getName()); // return the name of the constructor.
            System.out.println(Modifier.toString(con.getModifiers())); // return the modifier of the constructor in string format.
            System.out.println(con.getParameterCount()); // return the number of parameters of the constructor.
            System.out.println("******************");
        }
        // Disadvantage:
        // Reflection breaks the singleton. It can create multiple objects of the singleton class. It can access the private constructor of the class.
        // To resolve this issue, we can throw the exception from the private constructor.
        // Also breaks the encapsulation. It can access the private fields and methods of the class.
        // Reflection works runtime, so it make your code slow. So it's slow.
        // Creates the copmplexity in understanding. It is not easy to understand the code.
        Class eagleClass = Eagle.class;
        Constructor[] eagleCons = eagleClass.getDeclaredConstructors();
        for(Constructor con : eagleCons) {
            System.out.println("----------------Constructors-------------------");
            System.out.println(Modifier.toString(con.getModifiers()));
            con.setAccessible(true);
            Eagle eagle = (Eagle) con.newInstance();
            eagle.canFly();
            System.out.println("++++++++++++++++++++++++++");
        }
    }
}

// Reflection in Java is a process of examining or modifying the run time behavior of a class at run time.
// The java.lang.Class class provides many methods that can be used to get metadata, examine and change the run time behavior of a class.
// The java.lang and java.lang.reflect packages provide classes for java reflection.
// JVM loads the class and attach the java.lang.class object to it each and every time class loaded.
// The java.lang.Class class is used to represent the classes and interfaces in a running Java application.
// The java.lang.reflect package provides classes and interfaces for obtaining reflective information about classes and objects.
// Reflection is a powerful technique and can be used for a variety of purposes such as −
// 1. To get the metadata of a class (class name, methods, fields, constructors, etc.).
// 2. To examine and instantiate classes, interfaces, constructors, methods, and fields at run time.
// 3. To change the accessibility of fields, methods, and constructors.
// 4. To invoke methods dynamically.
// 5. To access and modify the fields of a class.
// 6. To access and modify the fields of an object.
// 7. To access and modify the methods of a class.
// 8. To access and modify the methods of an object.
// 9. To generate dynamic proxy.
// 10. To access and modify the runtime annotations of classes and methods.
// 11. To access and modify the package level information of a class.
// 12. To access and modify the array level information of a class.
// 13. To access and modify the enum level information of a class.
// 14. To access and modify the interface level information of a class.
// 15. To access and modify the constructor level information of a class.
// 16. To access and modify the method level information of a class.


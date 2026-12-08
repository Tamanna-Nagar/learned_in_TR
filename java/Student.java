import java.lang.Math;

public class Student
{
    // data variables, properties, fields, attributes, instance variables, state, member variables, instance fields:
    int age;
    String name;

    // methods, functions, procedures, behaviors, member functions, instance methods:
    void study() {
        System.out.println(name + " is studying");
    }

    Student() {
        System.out.println("Student object is created");
    }

    public int getAge() {
        return age;
    }
     public void setAge(int age) {
         this.age = age;
     }

     public static void main(String[] args)
     {
         Student mscStudent = new Student();
         Student mbaStudent = new Student();

         mscStudent.setAge(25);
         mbaStudent.setAge(30);
         int a = Math.abs(-1); // Math is a class coming from java.lang package(library) which is already present in JAVA.

         char var = 'a';
         char var1 = 65; // ASCII value of A
         char var2 = 97; // ASCII value of a - assigning int value but internally it will be converted to char automatically.
         char var3 = 65535; // maximum value of char
         System.out.println(var);
     }
}
// single line comment
/* multi line comment */
/** Documentation comment **/


// .java file must have only one public class and the name of the file must be the same as the name of the public class.
// If there is no public class in the file then the name of the file can be anything.
// Class can have variables, methods, constructor, nested classes, inner classes, static blocks, instance blocks, etc.

/** Main Method **/
// public static void main(String[] args)
// Starting point of the program
// JVM looks for this method to start the execution of the program
// It is mandatory to have this method in the program to run the program


// After changing the code of java file, we need to compile the file again to see the changes.
// If we don't compile the file, then the changes will not be reflected in the output.
// To compile the file, we need to run the command: javac <filename>.java
// To run the file, we need to run the command: java <filename> (without .class extension)

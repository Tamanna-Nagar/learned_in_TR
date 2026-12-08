package Inheritance;

public class GrandChild extends Child {
    String school;

    public String getSchool() {
        return school;
    }

    public void setSchool(String school) {
        this.school = school;
    }

    public static void main(String[] args) {
        GrandChild grandChild = new GrandChild();
        grandChild.setName("John");
        grandChild.setAddress("123 Main St");
        grandChild.setSchool("ABC School");

        System.out.println("Name: " + grandChild.getName());
        System.out.println("Address: " + grandChild.getAddress());
        System.out.println("School: " + grandChild.getSchool());

        // GrandChild2 grandChild2 = new GrandChild2();
    }
}


//class GrandChild2 extends Child, Child2 { }
// Error: Multiple inheritance is not supported in Java.


// There will be ambiguity of which method to call if both the parent classes have the same method. Also called as diamond problem.
// We can achieve polymorphism using Interface.
// Java does not support multiple inheritance. A class cannot extend more than one class.
// A class can implement multiple interfaces though.
// If a class extends a class and implements an interface, the class should extend the class first and then implement the interface.
// If a class implements multiple interfaces, it should implement the interfaces in the same line separated by commas.
// If a class extends a class and implements multiple interfaces, it should extend the class first and then implement the interfaces in the same line separated by commas.


// Form an is-a relationship. A GrandChild is a Child. Only Achieved through inheritance.
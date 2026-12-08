package Encapsulation;

public class Dog {
    String colour;
    String breed;
    String name;

    public void setColour(String colour){
        this.colour = colour;
    }

    public String getColour() {
        return colour;
    }

    public static void main(String[] args) {
        Dog dog = new Dog();
        dog.setColour("Black");
        System.out.println(dog.getColour());
    }
}

// Encapsulation is a mechanism of wrapping the data (variables) and code acting on the data (methods) together as a single unit.
// Encapsulation is defined as the wrapping up of data under a single unit. It is the mechanism that binds together code and the data it manipulates.
// bundle the data member and the function which work on the data together into a single class
// Encapsulation is a protective barrier that keeps the data safe within the class and accessible by the class itself.
// class takes ownership, use these function to access the data. It has a full control: loosely coupled.
//	Controls the data using function in class. Data should not move freely, we can keep it in under one class.
//	Steps to achieve:
//		Declare variable of class  as a private.
//Provide a public getters and setters to modify and view the value of the variables.

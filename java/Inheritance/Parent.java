package Inheritance;

public class Parent {
    String name;

    public static void staticMethod1(){
        System.out.println("Parent static method");
    }
    protected void method(){

    }
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}

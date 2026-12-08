package Inheritance;

public class Child2 extends Parent{
    String address;

    public void method2()
    {
        method();
    }
    public static void main(String[] args) {
        Child2 ch = new Child2();
        ch.method();
    }
}

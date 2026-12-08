package Inheritance;

public class Child extends Parent{
    String address;

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;

        Parent p = new Parent();
        p.method();
    }
}

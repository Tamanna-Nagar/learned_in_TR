package classes;

class Student{
    int rollNo;
    static int rollNoStatic;

    static class nestedCLass{
        void display1() {
            System.out.println("Roll No: " + rollNoStatic);
        }
    }

    class DOB {
        int date = 10;
        public void dobPrint() {
            System.out.println("DOB: " + date);
        }
    }

    class Address extends DOB{
        String city;

        void display(){
            int print = 10;
            System.out.println("Roll No: "+rollNo + print + rollNoStatic + city + date);
        }
    }
}

class nestedInnerCLass extends Student.DOB {
    nestedInnerCLass(){
        new Student().super();
        // when child class constructor is called, it will call parent class constructor first.
        // but here parent class is inner class, so it can only be accessed by the object of Student class.
    }
    public void show(){
        dobPrint();
    }
}

public class NextedWithInheritance extends Student.nestedCLass { // extend static class using outer class name
    public static void main(String[] args) {
        Student student = new Student();
        Student.Address address = student.new Address();
        address.display();
    }

    public void print(){
        display1(); // could not understand why this is working.
    }
}

package Interface;

public interface basicInterface {
    public void method();
    //default void method1();
    //private void method2()
    //protected void method3(){}
    
    //private int a;
    //protected int b;
    public int c = 0;
    int d = 0; // implicitly equal to public static final int d = 0;
}

class One implements basicInterface{
    public void method(){
        System.out.println("Method of One");
    }
}

class Two implements basicInterface{
    public void method(){
        System.out.println("Method of Two");
    }
}
class main
{
    public static void main(String[] args) {
        // basicInterface work as data type here for One and Two class
        basicInterface o = new One();
        basicInterface t = new Two();
        o.method(); // run time will decide that which method to call
        t.method();
    }
}


/*******************************************************************/
interface i1{
    void m1();
    void m2();
}

abstract class c1 implements i1{
    public void m1(){
        System.out.println("m1");
    }
    public abstract void m3();
}

class c2 extends c1{
    public void m2(){}
    public void m3(){}
}
// concrete class c2 must implement all the remained methods of interface i1 and abstract class c1


/*******************************************************************/
// Interface within a Interface
interface name{
    public void i1();

    interface address{
        public void i2();
    }
}

class a1 implements name{
    public void i1(){}
}

class a2 implements name.address{
    public void i2(){}
}

class a3 implements name, name.address{
    public void i1(){}
    public void i2(){}
}

/*******************************************************************/
// Interface within a class
class outer{
    protected interface inner{
        public void i1();
    }
}

class inner1 implements outer.inner{
    public void i1(){}
}
// inner1 class can have any access modifiers.
public class ChildConstructor extends Constructor{
    ChildConstructor()
    {
        System.out.println("Child Constructor");
    }
    ChildConstructor(int a)
    {
        System.out.println("Child Constructor with parameter");
    }
    public static void main(String[] args) {
        ChildConstructor c = new ChildConstructor(5);
    }
}

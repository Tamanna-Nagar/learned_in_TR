package GeeksForGeeks;

public class Decrease {

    public static void decrease(int n){
        for(int i=n; i>=0; i--)
        {
            System.out.print(i + " ");
        }
    }

    public static void main(String[] args) {
        Decrease decrease = new Decrease();
        decrease(5);
    }
}

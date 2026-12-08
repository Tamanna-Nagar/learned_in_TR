package classes;

class Pair<K,V>
{
    K key;
    V value;

    public void setPair(K key, V value)
    {
     this.key = key;
     this.value = value;
    }

    public Pair<K,V> getPair(){
        return this;
    }
}

// Generic Method
class NormalClass{
    public <T> void genericMethod(T object){  // <T> what type you want to accept
        System.out.println(object);
    }

    public <K,V> void genericMethod(Pair<K,V> pair1) {  // <K,V> what type you want to accept
        System.out.println(pair1.key + " " + pair1.value);
    }
}

public class GenericPair{
    public static void main(String[] args) {
        Pair<Integer, Float> p = new Pair<>();
        p.setPair(10,10.5f);
        System.out.println(p.key + " " + p.value);

        NormalClass nc = new NormalClass();
        nc.genericMethod(10);
        nc.genericMethod(new Pair<>());
        nc.genericMethod(p.getPair());

        nc.genericMethod(p);
    }
}

// can have n number of type parameters. Ex. Pair<K,V,T> or Pair<K,V,T,U....n> etc.

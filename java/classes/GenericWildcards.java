package classes;

import java.util.ArrayList;
import java.util.List;

class vehicle{

}

class Bus extends vehicle{
    public void printValue(List<vehicle> vehicleList){
    }

    // wild card method
    public void printUpperBound(List<? extends vehicle> vehicleList, List<? extends vehicle> vehicleList2){
        // vehicle and all it's child class can be passed as parameter.
        // here can pass two different type of list, but both should be child of vehicle.
    }

    // wild card method
    public void printLowerBound(List<? super vehicle> vehicleList, List<? super vehicle> vehicleList2){
        // vehicle and all it's parent class can be passed as parameter.
    }

    public <T extends vehicle> void genericMethod(List<T> list, List<T> list2){
        // here can't pass two different type of list. Have to pass only one type of list.
    }

    // diff between wildcard and generic method::
    /*
    * 1. Wildcard method can have any type of object for different parameters, but generic method can have only one type of parameter.
    * 2. Wildcard method can use Super keyword, but generic method can't use super keyword
    * 3. Wildcard can't have multiple type parameters (ex. ? ? ? ? ), but generic method can have multiple type parameters(<K,Y,T,L>).
    * */

    //unbound
    public void printUnbound(List<?> source) {
        // can pass any type of list
        // when you don't know what type of list you will get
        //generic methods presents in Object class , to use those can be create unbound method.

        Object ob = source.get(0);
    }
}

public class GenericWildcards {
    public static void main(String[] args) {
        vehicle v = new vehicle();
        Bus b = new Bus();

        List<vehicle> vehicleList =  new ArrayList<>();
        vehicleList.add(new Bus());
        vehicleList.add(new vehicle());


        List<Bus> busList =  new ArrayList<>();

        v = b; // this is valid
        // because vehicleList has vehicle type and any other child class object if you may have, but busList has only Bus type object.
        // busList = vehicleList; // compile time error
        //vehicleList = busList;

        b.printValue(vehicleList); // compile time error
        //b.printValue(busList); // here wildcard come

        b.printUpperBound(busList, vehicleList);
        b.printUpperBound(vehicleList, vehicleList);

        b.printLowerBound(vehicleList, vehicleList);
        //b.printLowerBound(busList);
        b.printLowerBound(new ArrayList<Object>(), new ArrayList<vehicle>());

        //b.genericMethod(vehicleList, busList); // can't pass two different type of list
    }
}

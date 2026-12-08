package classes;

public enum EnumTest {
    MATH, HINDI, SCIENCE, ENGLISH, SOCIAL_SCIENCE;
    /*
    * common functions:
    * 1. values() - It returns an array of enum constants.
    * 2. valueOf(String name) - It returns the enum constant of the specified string value, if exists.
    * 3. ordinal() - It returns the index of the enum constant.
    * 4. name() - It returns the name of the enum constant.
    * */
    public static void main(String[] args) {
        for(EnumTest et : EnumTest.values()){ // values() - It returns an array of enum constants. Used to iterate over enum constants.
            System.out.println(et); // It will print the name of the enum constant.
            System.out.println(et.ordinal()); // It will print the index of the enum constant.
            System.out.println(et.name()); // It will print the name of the enum constant.
            System.out.println("******************");
        }
        EnumTest et = EnumTest.valueOf("MATH"); // valueOf(String name) - It returns the enum constant of the specified string value, if exists.
        System.out.println(et);
    }
}
// It cannot be initiated as internally it create private constructor
// If you have not assigned any value to enum constants, then internally it will assign index value to it.
// Ex. MATH=0, HINDI=1, SCIENCE=2, ENGLISH=3, SOCIAL_SCIENCE=4
// If you have assigned any value to enum constants, then internally it will assign that value to it.
// Ex. MATH=10, HINDI=20, SCIENCE=30, ENGLISH=40, SOCIAL_SCIENCE=50
// We can have methods, variables, constructors, and main method in enum.


enum customEnum{
    Monday(1,"First Day"),
    Tuesday(2,"Second Day"),
    Wednesday(3,"Third Day"),
    Thursday(4,"Fourth Day"),
    Friday(5,"Fifth Day"),
    Saturday(6,"Sixth Day"),
    Sunday(7,"Seventh Day");

    private int day;
    private String dayName;

    customEnum(int day, String dayName) {
        // If you don't declare private constructor, then in byte code it will be private only.
        // Constructor is always private in enum. It cannot be initiated.
        // Private constructor can be initiated only within the enum.
        // Monday(1, "First Day") - It is calling the constructor of the enum.
        this.day = day;
        this.dayName = dayName;
    }

    public int getDay(){
        return day;
    }

    public static void print(){
        for(customEnum ct : customEnum.values()){
            System.out.println(ct.getDay());
            System.out.println(ct.dayName);
        }
    }

    public static void main(String[] args) {
        customEnum.print();
        //classes.customEnum ct = new classes.customEnum(1, "First Day"); // Enum cannot be initiated.
        customEnum ct = customEnum.valueOf("Monday");
        System.out.println(ct.getDay());
    }
}

// for customized enum, private constructor must be there. It is mandatory.
// declared variables and methods would be for each enum constant.
// for each enum constant, there will be different pair of variables and methods. Just like instance variables and methods.
//  It is not necessary to have a semicolon at the end of the enum constant list.
// whatever method you want as a CLASSLEVEL, it has to be static.
// All constants will have the same method.

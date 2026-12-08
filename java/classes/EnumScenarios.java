package classes;

public enum EnumScenarios {
    //Override
    MATH(20),
    HINDI(30),
    SCIENCE(40),
    ENGLISH(40){
        @Override
        public void dummyMethod(){ // This method will override the dummyMethod of classes.EnumScenarios
            System.out.println("Overridden Method");
        }
    };
    private int score;
    EnumScenarios(int score){
        this.score = score;
    }
    public void dummyMethod(){
        System.out.println("Dummy Method");
    }
    public static void main(String[] args) {
        EnumScenarios es1 = EnumScenarios.valueOf("MATH");
        es1.dummyMethod();
        System.out.println(es1);

        es1 = EnumScenarios.ENGLISH;
        es1.dummyMethod();
    }
}

enum abstraction{
    MATH{
        @Override
        public void dummyMethod(){
            System.out.println("Overridden Method");
        }
    },
    HINDI{
        @Override
        public void dummyMethod(){
            System.out.println("Overridden Method");
        }
    },
    SCIENCE{
        @Override
        public void dummyMethod(){
            System.out.println("Overridden Method");
        }
    };
    public abstract void dummyMethod();
    public static void main(String[] args) {
        abstraction es1 = abstraction.valueOf("MATH");
        es1.dummyMethod();
        System.out.println(es1);
    }
}
// Each enum constant is an object of the enum type.
// Each enum constant will have methods, variables, constructors, and main method.
// Enum constant can override the method.
// Enum constant can have abstract method. If you have abstract method in enum, then each enum constant should override that method.

interface EnumInterface{
    public String interfaceMethod();
}
enum interfaceScenario implements EnumInterface{
    One,
    Two,
    Three;

    @Override
    public String interfaceMethod() {
        System.out.println("Interface Method");
        return this.name().toLowerCase(); // this.name() = "One", "Two", "Three" whichever constant is calling this method.
    }

    public static void main(String[] args) {
        interfaceScenario is = interfaceScenario.One;
        System.out.println(is.interfaceMethod());
    }
}
// Enum can implement interface.
// Enum can override the interface method.
// Implemented method will be for each enum constants.
//Note:  After constant declaration, whatever you have inside ENum it will be for each constant.



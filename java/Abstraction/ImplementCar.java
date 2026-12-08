package Abstraction;

public class ImplementCar extends AbstractCar implements Car
{

    // must implement methods from the Interface.
    @Override
    public void applyBreak()
    {

    }

    @Override
    public void increaseSpeed()
    {

    }

    @Override
    public void changeGear() {

    }


    // must implement methods from the inherited Abstract class or mark this class a ABSTRACT.
    // for Abstractclass method, not compulsory to write @override
    @Override
    public void start(){

    }

    public void stop(){

    }

    public static void main(String[] args)
    {
        ImplementCar car = new ImplementCar();
    }
}
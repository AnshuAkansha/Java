package test.staticDynamic;

public class Main {

    public static void main(String[] args)
    {
        Dog d = new Dog();
        d.sound(); //abstract
        d.eat();//eat is default method
        AnimalInterface.info();//static method
    }
}

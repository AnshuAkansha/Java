package test.staticDynamic;

public interface AnimalInterface {
    default void eat() //default method
    {
        System.out.println("Animal is eating");
    }

    void sound(); //abstract method

    static void info() //static method
    {
        System.out.println("Animals are living beings");
    }
}

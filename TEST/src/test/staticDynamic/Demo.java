package test.staticDynamic;

public class Demo {
    static void sound()
    {
        System.out.println("Animal sound");
    }
    static class Dog extends Demo{

        static void sound()
        {
            System.out.println("Dog barks");
        }
    }
    public static void main(String[] args)
    {
        Demo a = new Demo.Dog(); //static binding - the method based on the reference type (Animal)
        a.sound();
    }
}

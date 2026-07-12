package test.staticDynamic;

public class Dog implements AnimalInterface {

    @Override
    public void sound() {
        System.out.println("Bark");
    }
}

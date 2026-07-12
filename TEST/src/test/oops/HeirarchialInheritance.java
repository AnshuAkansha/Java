package test.oops;

public class HeirarchialInheritance {
    class Animal {

        void eat() {
            System.out.println("Eating");
        }
    }

    class Dog extends Animal {

        void bark() {
            System.out.println("Bark");
        }
    }

    class Cat extends Animal {

        void meow() {
            System.out.println("Meow");
        }
    }
}

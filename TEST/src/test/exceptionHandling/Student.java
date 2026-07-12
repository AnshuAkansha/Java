package test.exceptionHandling;

public class Student {
     void vote(int age) throws InvalidAgeException {

        if (age < 18) {
            throw new InvalidAgeException("Age must be 18");
        }
    }
}

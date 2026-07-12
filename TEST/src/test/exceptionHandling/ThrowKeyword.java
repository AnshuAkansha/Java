package test.exceptionHandling;

public class ThrowKeyword {

        static void checkAge(int age) {

            if (age < 18) {
                throw new ArithmeticException("Not Eligible");//Used to explicitly throw an exception.
            }

            System.out.println("Eligible");
        }

        public static void main(String[] args) {

            checkAge(15);
        }
//output ArithmeticException: Not Eligible
}

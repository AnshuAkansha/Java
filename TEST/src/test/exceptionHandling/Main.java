package test.exceptionHandling;

public class Main {
    public static void main(String[] args)
    {
        try {
            int result = 10 / 0;
        } catch (ArithmeticException e) {
            System.out.println("Cannot divide by zero");
        }

            System.out.println("Program continues...");
    }
}
/*
*                Object
                   │
             Throwable
             /        \
        Error      Exception
                     │
        -------------------------
        │                       │
 Checked Exceptions     RuntimeException
                              │
                   Unchecked Exceptions
* */
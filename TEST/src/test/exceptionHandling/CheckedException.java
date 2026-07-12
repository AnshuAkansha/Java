package test.exceptionHandling;

import java.io.FileReader;
import java.io.IOException;

public class CheckedException {
    public static void main(String[] args) {

        try {
            FileReader fr = new FileReader("abc.txt");
        } catch (IOException e) {
            System.out.println("File not found");
        }
    }
}

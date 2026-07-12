package test.java.methods;

import java.util.Arrays;
import java.util.stream.Collectors;

public class ConvertToUppercase {
   // String input = "anshuAkansha";
    public static void main(String[] args)
    {
        String input = "leetcode";

        String result =Arrays.stream(input.split(""))
                .map(String::toUpperCase) // Converts each single-letter string to uppercase
                .collect(Collectors.joining());
       System.out.println(result);
    }

}
/*Given a list of strings, convert all strings to uppercase and filter out strings whose length is less than 4.
* */
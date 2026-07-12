package test.java.methods;

import java.util.stream.Collectors;

public class sortCharFrequencyVersion2 {
    public static void main(String[] args)
    {
        String s = "ssrrnntttthhhdgvgdcvhegcerhgverhvbeffrfrfrfrffrfrfrf";
        String t = s.chars().sorted() // Sorts the primitive integer stream in ascending order
                .mapToObj(c->String.valueOf((char) c)) // Converts each int code point to a String character
                .collect(Collectors.joining()); // Joins all characters together sequentially
        System.out.println(t);
    }
}

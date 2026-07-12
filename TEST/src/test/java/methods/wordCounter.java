package test.java.methods;

import java.util.Map;
import java.util.stream.Collectors;

public class wordCounter {
    /*String para = "this is is the is this is this is i a am tough";

    para.toLowerCase().chars().filter(c->c>='a' && c<='z').boxed()
    .collect(Collectors.groupingBy(c->c, Collectors.counting())).entrySet().stream().max()*/
    public static void main(String[] args)
    {
        String paragraph = "The cream rises to the top.";

        Map.Entry<Integer, Long> mostFrequentChar = paragraph.toLowerCase().chars()
            .filter(c -> c >= 'a' && c <= 'z') // IntStream: Keep only alphabets
            .boxed()                           // Converts IntStream to Stream<Integer> so we can group
            .collect(Collectors.groupingBy(
                    c -> c,
                    Collectors.counting()
            ))
            .entrySet().stream()
            .max(Map.Entry.comparingByValue())
            .orElse(null);

        if (mostFrequentChar != null) {
            char actualChar = (char) mostFrequentChar.getKey().intValue();
            System.out.println("Most frequent character: '" + actualChar +
                    "' with a count of " + mostFrequentChar.getValue());
        }
    }
}
/*
*
* */
package test.java.methods;

import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class SortCharFrequency {
    public static void main(String[] args) {
        String s = "aaabbacssscaabacbba";
        Map<Character,Long> frequencyMap = s.chars().mapToObj(c-> (char) c).collect(Collectors.groupingBy(Function.identity(),Collectors.counting()));

      /*  String s = "aaabbacssscaabacbba";

        Map<Character, Long> frequencyMap = s.chars()
                .boxed() // Converts IntStream to Stream<Integer>
                .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
*/
        System.out.println(frequencyMap);
    }
}

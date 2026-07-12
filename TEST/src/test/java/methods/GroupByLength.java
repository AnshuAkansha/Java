package test.java.methods;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class GroupByLength {
    public static void main(String[] args)
    {
        List<String> input = Arrays.asList("anshuakansha","riya singh","angad","avtaansh","priyank");
        Map<Integer, List<String>> res = input.stream().collect(Collectors.groupingBy(s->s.length()));
        System.out.println(res);
    }
}
/*
* Group by Length: Given a list of words, group them by their length.

Example Input: ["apple", "bat", "car", "banana"]

Expected Output: A Map: {3=[bat, car], 5=[apple], 6=[banana]}
* */
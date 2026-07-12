package test;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Part2 {
    public static Map<String, Integer> summarize(List<Enteries> entries) {

        Map<String, Integer> result = new HashMap<>();

        for (Enteries entry : entries) {

            result.put(
                    entry.status,
                    result.getOrDefault(entry.status, 0) + entry.amount
            );
        }

        return result;
    }
    public static void main(String[] args) {

        List<Enteries> entries = Arrays.asList(
                new Enteries("a1", 100, "success", 1000),
                new Enteries("a2", 200, "failed", 1001),
                new Enteries("a3", 50, "success", 1002)
        );

        System.out.println(summarize(entries));
    }
}

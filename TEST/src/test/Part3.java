package test;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Part3 {
    public static  Map<Integer, Map<String, Integer>>  summarize(List<Enteries> entries, int bucketSize) {

        Map<Integer, Map<String, Integer>>  result = new HashMap<>();

        for (Enteries entry : entries) {

            int bucket = (int) (entry.timestamp / bucketSize);

            // create inner map if bucket not present
            result.putIfAbsent(bucket, new HashMap<>());

            Map<String, Integer> statusMap = result.get(bucket);

            statusMap.put(
                    entry.status,
                    statusMap.getOrDefault(entry.status, 0) + entry.amount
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

        System.out.println(summarize(entries,1000));
    }
}

package test;

import java.util.Arrays;
import java.util.List;

public class Part1 {
    public static int summarize(List<Enteries> entries) {
        int total = 0;

        for (Enteries entry : entries) {
            if ("success".equals(entry.status)) {
                total += entry.amount;
            }
        }

        return total;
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

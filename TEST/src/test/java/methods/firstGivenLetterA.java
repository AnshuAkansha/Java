package test.java.methods;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class firstGivenLetterA {
    public static void main(String[] args)
    {
        List<String> list = Arrays.asList("Anshu", "Arpan", "Akansha", "Anmol", "Gautam", "Helsinki");
        List<String> res = list.stream().filter(e->e.startsWith("A")).collect(Collectors.toList());
        System.out.println(res);
    }
}
/*
* First Element Starting with 'A':
* */
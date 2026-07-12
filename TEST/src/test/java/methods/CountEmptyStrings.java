package test.java.methods;

import java.util.Arrays;
import java.util.List;

public class CountEmptyStrings {
    public static void main(String[] args)
    {
         List<String> input = Arrays.asList("Anshu","", "Usha", "Param", "Vijaya","", "","",null);
         Long countRes = input.stream().filter(e->e==null||e.isEmpty()).count();

         System.out.println(countRes);
    }
}

package test.java.methods;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class NonRepeatedCharStreams {
    private static char useStreams(String s)
    {
        char[] newArr = s.toCharArray();
        char res = IntStream.range(0, newArr.length).mapToObj(i->newArr[i]).collect(Collectors.groupingBy(c->c, LinkedHashMap::new, Collectors.counting()))
                .entrySet().stream().filter(e->e.getValue()==1).map(Map.Entry::getKey).findFirst().orElse(' ');
        return res;
    }
    public static void main(String[] args)
    {
        String s = "leetcode";
        char result = useStreams(s);
        LinkedHashMap<Character,Integer> map = new LinkedHashMap<>();
        for(char c : s.toCharArray())
        {
            map.put(c, map.getOrDefault(c,0)+1);
        }
        for(char key : map.keySet())
        {
            int freq = map.get(key);
            if(freq == 1)
            {
                System.out.println(key);
            }

        }
    }
}
/*
*  First non-repeated character using streams
* input: leetcode
* output: l
* --LinkedHashMap
* --stream are of 3 types supported in java IntStream, LongStream, DoubleStream so CharStream wont work
* --if you want to stream over String or chars below is the 3 methods:-
* 1. Stream directly from the String
*    s.chars() // Returns an IntStream
*     .forEach(c -> System.out.print((char) c));
* 2. Wrap the char[] using IntStream
* char[] newArr = s.toCharArray();
*    IntStream.range(0, newArr.length)
*             .mapToObj(i -> newArr[i]) // Maps to Character objects if needed
*             .forEach(System.out.print);
* 3. Stream as String tokens
* Arrays.stream(s.split("")) // Returns a Stream<String> of single-char strings
*          .forEach(System.out.print);
* */
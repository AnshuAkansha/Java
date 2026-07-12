import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class StreamAPI {
   /* Find the first non-repeated character in a string using Streams
    Example:
    Input → "swiss"
    Output → 'w'*/
public static void main(String[] args)
{

    String s = "swiss";
    char[] arr = s.toCharArray();
    Character result =
            IntStream.range(0, arr.length)
                    .mapToObj(i -> arr[i])   // convert to Character
                    .collect(Collectors.groupingBy(
                            x -> x,
                            LinkedHashMap::new,
                            Collectors.counting()
                    ))
                    .entrySet()
                    .stream()
                    .filter(e -> e.getValue() == 1)
                    .map(Map.Entry::getKey)//this I forgot in below code writing practise
                    .findFirst()
                    .orElse(null);
    System.out.println(result);
   /* Character c = IntStream.range(0, arr.length).mapToObj(i->arr[i])
            .collect(Collectors.groupingBy(a->a,LinkedHashMap::new, Collectors.counting()))
            .entrySet().stream().filter(e->e.getValue()==1).findFirst().orElse(null);*/

    //-------///---------------------------------------///
  /*2.  Find the frequency of each element in a list using Streams

    Example:
    Input → [1, 2, 2, 3, 3, 3]
    Output → {1=1, 2=2, 3=3} now same make me understand this*/
    //map the char and find count and print the entry set in this style
    int[] arrOne =  {1, 2, 2, 3, 3, 3};
    Map<Integer,Long> resultMap = Arrays.stream(arrOne).boxed()
            .collect(Collectors.groupingBy(a->a,Collectors.counting()));
    System.out.println("res2--"+resultMap);

    //-------///---------------------------------------///
/*3. Remove duplicates from a list while maintaining order
        Example:
        Input → [3,1,2,3,4,1]
        Output → [3,1,2,4]*/
    int[] aarrTwo = {3,1,2,3,4,1};
    //if it already exist in map then remove from map because it tells that these are duplicate ones
    //count map and in order and then append them in result in the same order but only a single instance of them
    List<Integer> listResult = Arrays.stream(aarrTwo).boxed().distinct().collect(Collectors.toList());
    System.out.println("arrrList----"+listResult);

    //-------///---------------------------------------///
    /*
    4. Convert a list of strings to uppercase using Streams
        Input → ["a", "b", "c"]
        Output → ["A", "B", "C"]*/
    List<String> str = new ArrayList<>();
    str.add("A");
    str.add("B");
    str.add("C");
    str.add("D");
    List<String> res = str.stream().map(String::toUpperCase).collect(Collectors.toList());
    System.out.println("uppercase----"+res);
  /*
    /// /////////-------------------////////////////////////
    Count strings starting with a given letter
    Input → ["apple", "banana", "apricot"], letter = "a"
    Output → 2*/
    String[] arrString = {"apple", "banana", "apricot"};
    char letter = 'a';
    long count = Arrays.stream(arrString)
            .filter(ch -> ch.startsWith(String.valueOf(letter)))
            .count();
    System.out.println("count----"+count);
}

}

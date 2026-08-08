package arrays;

import java.util.Arrays;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class aristaArrayQuest {
    public static void main(String[] args)
    {
        int[] nums = {1,1,1,2,2,3,1,2,3,3};
        Map<Integer, Long> map = Arrays.stream(nums).mapToObj(Integer::valueOf).collect(Collectors.groupingBy(Function.identity(),Collectors.counting()));
        int keySet = map.keySet().size();
        int[] res = new int[2*keySet];
        int i=0;
        for(int key : map.keySet())
        {
            int freq = map.get(key).intValue();
            res[i++]=key;
            res[i++]=freq;
        }
        System.out.println(Arrays.toString(res));
    }
}
/*
* [1,1,2,1,3,2,3,3] => [1,3,2,3,3,3]
* map, map-loop over, put number and freq and dont make new array
* */
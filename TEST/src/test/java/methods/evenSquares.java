package test.java.methods;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class evenSquares {
    public static void main(String[] args)
    {
        List<Integer> list = Arrays.asList(1, 2, 3, 4, 56, 10, 12, 39, 99, 100);
        List<Integer> res = list.stream().filter(e->e%2==0).map(e->e*e).collect(Collectors.toList());
        System.out.println(res);
    }
}
/**
 * Find Even Squares: Given a list of integers, find the squares of all even numbers. (e.g., [1, 2, 3, 4] $\rightarrow$ [4, 16]).
 */
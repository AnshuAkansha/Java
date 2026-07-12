package test.iterator;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class iterator {
    public static void main(String[] args)
    {
        List<String> fruits = new ArrayList<>();
        fruits.add("apple");
        fruits.add("orange");
        fruits.add("kiwi");
        Iterator<String> itr = fruits.iterator();
        while(itr.hasNext())
        {
            System.out.println(itr.next());
        }
    }
}
/*
* 3 imp methods
* next() returns the current element
* hasNext() true or false if next item exist or not
* remove() removes the current element safely
* */
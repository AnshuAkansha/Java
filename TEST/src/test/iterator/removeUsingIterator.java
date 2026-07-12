package test.iterator;

import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

public class removeUsingIterator {
    public static void main(String[] args)
    {
        List<Integer> list =  Arrays.asList(1,2,3,4,5,6);
        Iterator<Integer> itr = list.iterator();
        while(itr.hasNext())
        {
            if(itr.next()==2)
            {
                itr.remove();
            }
            System.out.println(itr.next());
        }
    }
}

package test.java.methods;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class StudentComparable implements Comparable<StudentComparable>{
        int age;
        public StudentComparable(int a)
        {
            this.age = a;
        }
        @Override
        public int compareTo(StudentComparable s)
        {
            return Integer.compare(this.age, s.age);
        }

    public static void main(String[] args)
    {
        List<StudentComparable> list = new ArrayList<>();
        list.add(new StudentComparable(10));
        list.add(new StudentComparable(15));
        list.add(new StudentComparable(20));
        Collections.sort(list);
        for(int i=0; i<list.size(); i++)
        {
            System.out.println(list.get(i).age);
        }

    }
}

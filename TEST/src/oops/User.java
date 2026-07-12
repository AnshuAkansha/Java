package oops;

import java.util.ArrayList;
import java.util.List;

//encapsulation
public class User {
    private int id;//we make private in encapsulation so that no other class can edit this from outside
    private String email;

    public User(int i, String mail) {
        this.id = i;
        this.email = mail;
    }
    private List<User> removeDuplicates(List<User> employees)
    {
         employees.stream().distinct().toList();//forEach(e->e.email);
        return employees;
    }
    public static void main(String[] args)
    {
        List<User> employee = new ArrayList<>();
        employee.add(new User(1,"anshu"));
        employee.add(new User(2,"akansha"));
        employee.add(new User(3,"priya"));
        employee.add(new User(4,"priya"));
        employee.add(new User(4,"rishab"));
        System.out.println(employee);
    }
}

package test.java.methods;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class ageLimit {


        static class User {
            String name;
            int age;

            public User(String name, int age) {
                this.name = name;
                this.age = age;
            }

            // Overriding toString so the list prints out beautifully
            @Override
            public String toString() {
                return name + " (" + age + ")";
            }
        }

        public static void main(String[] args) {
            List<User> users = new ArrayList<>();
            users.add(new User("anshu", 28));
            users.add(new User("vijaya", 30));
            users.add(new User("kuhu", 10));
            users.add(new User("pihu", 15));

            // --- Using Streams to filter and collect ---
            List<User> minors = users.stream()
                    .filter(u -> u.age < 18) // Keeps only users under 18
                    .collect(Collectors.toList()); // Collects them into a new List

            System.out.println("Minors list: " + minors);
            // Output will be: [kuhu (10), pihu (15)]
        }
    /*class User
    {
        String name;
        int age;

        public User(String name, int age) {
            this.name = name;
            this.age = age;
        }
        @Override
        public String toString() {
            return name + " (" + age + ")";
        }

    }

    public static void main(String[] args)
    {
        List<User> res = new ArrayList<>();
        List<User> users = new ArrayList<>();

        users.add(new User("anshu", 28));
        users.add(new User("vijaya", 30));
        users.add(new User("kuhu", 10));
        users.add(new User("pihu", 15));
       users.stream().filter(e->e.getage()<18).collect(Collectors.toList());
    }*/
}
/*Given a list of User objects (each having an age property), check if any user is under the age of 18 (returns a boolean).
* */
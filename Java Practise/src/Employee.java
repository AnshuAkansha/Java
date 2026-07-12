import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class Employee {
    String name;
    int salary;
    public Employee(String name, int salary) {
        this.name = name;
        this.salary = salary;
    }
    @Override
    public String toString() {
        return "Employee{name='" + name + "', salary=" + salary + "}";
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getSalary() {
        return salary;
    }

    public void setSalary(int salary) {
        this.salary = salary;
    }

    public static void main(String[] args)
    {
        Employee name1 = new Employee("ANSHU", 50000);
        Employee name2 = new Employee("AKANSHA", 100000);
        Employee name3 = new Employee("PALLAB", 10000);
        Employee name4 = new Employee("KAYAN", 2000);
        List<Employee> employeeList = new ArrayList<>();
        employeeList.add(name1);
        employeeList.add(name2);
        employeeList.add(name3);
        employeeList.add(name4);
        List<Employee> result =  employeeList.stream()
                .sorted(Comparator.comparing(Employee::getSalary).reversed()
                        .thenComparing(Employee::getName)).collect(Collectors.toList());
        System.out.println(result);
    }
}

package JavaContent;

import java.util.HashSet;
import java.util.Objects;

public class Employee
{
    String name;
    int age;

    public Employee(String name, int age)
    {
        this.name = name;
        this.age = age;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Employee employee = (Employee) o;
        return age == employee.age && Objects.equals(name, employee.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, age);
    }
}

class MainClass
{
    public static void main(String[] args) {
        Employee emp1 = new Employee("Tamanna", 28);
        Employee emp2 = new Employee("Tamanna", 28);

        HashSet<Employee> set = new HashSet<>();
        set.add(emp1);
        set.add(emp2);

        System.out.println(emp1.equals(emp2));                    // false before, true after
        System.out.println(emp1.hashCode() == emp2.hashCode());   // false before, true after
        System.out.println(set.size());                           // 2 before, 1 after
    }
}

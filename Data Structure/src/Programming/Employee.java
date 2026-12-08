package Programming;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class Employee {
    private int id;
    private String name;
    private int age;
    private int salary;

    public Employee(int id, String name, int age, int salary){
        this.id = id;
        this.name = name;
        this.age = age;
        this.salary = salary;
    }
    public int getAge() {
        return age;
    }

    public int getSalary() {
        return salary;
    }

    @Override
    public String toString() {
        return "Employee{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", age=" + age +
                ", salary=" + salary +
                '}';
    }
}

class employeeSort {
    public static void main(String[] args) {
        List<Employee> employeeList = new ArrayList<>();

        Employee e1 = new Employee(1, "John", 30, 50000);
        Employee e2 = new Employee(2, "Tom", 25, 40000);
        Employee e3 = new Employee(3, "Lion", 20, 30000);
        Employee e4 = new Employee(4, "Leena", 28, 20000);
        Employee e5 = new Employee(5, "Mon", 32, 10000);
        Employee e6 = new Employee(6, "Rachel", 32, 50000);

        employeeList.add(e1);
        employeeList.add(e2);
        employeeList.add(e3);
        employeeList.add(e4);
        employeeList.add(e5);
        employeeList.add(e6);

        // Sort by age
        employeeList.sort(Comparator.comparingInt(Employee::getAge).thenComparing(Comparator.comparingInt(Employee::getSalary)));
        employeeList.forEach(System.out::println);
        employeeList.sort(Comparator.comparingInt(Employee::getSalary).reversed());
        System.out.println("After sorting by salary in descending order:");
        employeeList.forEach(System.out::println);

        Collections.reverse(employeeList);
        employeeList.forEach(System.out::println);

    }
}

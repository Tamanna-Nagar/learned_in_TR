package Programming;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class CustomComparator implements Comparator<Employee> {

    @Override
    public int compare(Employee o1, Employee o2) {
        return Integer.compare(o1.getAge(), o2.getAge());
    }
}

class mainClass
{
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

        Collections.sort(employeeList, new CustomComparator());
        employeeList.forEach(System.out::println);
        Collections.sort(employeeList, Comparator.comparingInt(Employee::getSalary).reversed());
        employeeList.forEach(System.out::println);
        Collections.sort(employeeList, (o1, o2) -> Integer.compare(o2.getAge(), o1.getAge()));
        employeeList.forEach(System.out::println);
    }
}

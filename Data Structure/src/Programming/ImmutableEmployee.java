package Programming;

import java.util.List;

public final class ImmutableEmployee {
    private final String  name;
    private final String department;
    private final List<Address> addess;

    public ImmutableEmployee(String name, String department, List<Address> address){
        this.name = name;
        this.department = department;
        this.addess = address;
    }

    public List<Address> getAddess() {
        return addess;
    }
    public String getName() {
        return name;
    }
    public String getDepartment() {
        return department;
    }
}

class Address{
    private final String area;
    private final String city;
    private final String state;

    Address(String area, String city, String state) {
        this.area = area;
        this.city = city;
        this.state = state;
    }
}

class implement {
    public static void main(String[] args) {
        ImmutableEmployee emp = new ImmutableEmployee("Tamanna", "TR", List.of(new Address("Ameerpet", "Hyderabad", "Telangana")));
        System.out.println(emp.getAddess());
    }
}
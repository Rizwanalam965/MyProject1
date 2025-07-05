package Encapsulation;

public class EmployeeDriver {
    public static void main(String[] args) {
        Employ e = new Employ();
        e.setId(5);
        e.setName("Rizwan");
        e.setSalary(20000.01);
        System.out.println("Employee Name is: "+e.getName());
        System.out.println("Employee Id is : "+e.getId());
        System.out.println("Employee salary is:"+e.getSalary());
    }
}

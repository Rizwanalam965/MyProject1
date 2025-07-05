package Constructor;

public class Employee {
    String name;
    int emp_id;
    public static void main(String[] args) {
        Employee e1 = new Employee();
        Employee e2 = new Employee();
        Employee e3 = new Employee();
        System.out.println("Employee 1  "+e1.name+"  "+e1.emp_id);
        System.out.println("Employee 2  "+e1.name+"  "+e1.emp_id);
        System.out.println("Employee 3  "+e1.name+"  "+e1.emp_id);
    }
}

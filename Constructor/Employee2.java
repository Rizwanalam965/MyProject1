package Constructor;

public class Employee2 {
    String name ="Rizwan";
    int emp_id = 101;

    public static void main(String[] args) {
        Employee2  e1 = new Employee2();
        Employee2  e2 = new Employee2();
        Employee2  e3 = new Employee2();
        System.out.println(e1.name +" "+e1.emp_id);
        System.out.println(e2.name+" "+ e1.emp_id);
        System.out.println(e3.name+ " "+e3.emp_id);

    }
}

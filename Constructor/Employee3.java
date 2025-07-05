package Constructor;

public class Employee3 {
    String name;
    int emp_id;
    public static void main(String[] args) {
        Employee3 e1 = new Employee3();
        Employee3 e2 = new Employee3();
        Employee3 e3 =new Employee3();
        e1.name="Rizwan alam";
        e1.emp_id=100;
        e2.name ="john";
        e2.emp_id=101;
        e3.name="Ankit";
        e3.emp_id=102;


        System.out.println(e1.name+" "+ e1.emp_id);
        System.out.println(e2.name+" "+e2.emp_id);
        System.out.println(e3.name+" "+e3.emp_id);
    }
}

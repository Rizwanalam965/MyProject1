package Constructor;

public class Employee4 {
    String name;
    int emp_id;
    Employee4(String name, int emp_id){
        this.name=name;
        this.emp_id=emp_id;
    }
    public static void main(String[] args) {
        Employee4  e1 = new Employee4("Rizwan",100);
        Employee4 e2 = new Employee4("Ankit ",101 );

        System.out.println("Employe Name is "+e1.name+"  Employee id is "+e1.emp_id);
        System.out.println("Emoloye Nmae is "+e2.name+"  Employee id is  "+e2.emp_id);


    }
}

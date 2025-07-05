package Encapsulation;

public class Employe2Driver {
    public static void main(String[] args) {
        Employ2 e2 = new Employ2();
        e2.setName("mohan");
        e2.setId(125);
        e2.setSalary(2000000);
        System.out.println(e2.getName());
        System.out.println(e2.getId());
        System.out.println(e2.getSalary());
    }
}

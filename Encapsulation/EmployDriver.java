package Encapsulation;

public class EmployDriver {
    public static void main(String[] args) {
        Employ e1 = new Employ();
        // e1.name ="mohan"; 
        //here we cannot access directly of the class member  so we need to define set method and  we can get the value with the  help of getter method.

        e1.setName("rizwan");
        System.out.println("Name is "+e1.getName());
    }
}

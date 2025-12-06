package Comparator;

public class Employ {
    String name;
    int id;
    double salary;

    Employ(String name , int id , double salary){
        this.name=name ;
        this.id=id;
        this.salary=salary;
    }

    public String toString(){
        return "name is :"+name+" ID is: "+id+" Salary is :"+salary;

    }
}

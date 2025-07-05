package Encapsulation;

public class Employ2 {
    private String name;
    private int id;
    private double salary;
    public void setName(String name)
    {
        // validation
        this.name=name;
    }
    public String getName(){
        return name;
    }
    public void setId(int id)
    {
        // validation
        this.id=id;
    }
    public int getId()
    {
        return id;
    }
    public void setSalary(double salary)
    {
        // validation
        this.salary=salary;
    }
    public double getSalary()
    {
        return salary;
    }
}

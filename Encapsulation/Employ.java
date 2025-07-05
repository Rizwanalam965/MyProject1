package Encapsulation;

public class Employ {
    private String name;
    private int id;
    private double salary;

    public void setName(String n)
    {
        name =n;
    }
    
    public String getName()
    {
        //validation
        return name;

    }

    public void setId(int i)
    {
        id=i;
    }
    public int getId()
    {
        // validation
        return id;
    }

    public void setSalary(double sal)
    {
        salary =sal;
    }
    public double getSalary()
    {
        // validation
        return salary;
    }
}

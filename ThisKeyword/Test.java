package ThisKeyword;

public class Test {
    //instance variable 
    int i;
    // ! if here instance variable name and local variable  name  same  then  local variable will not assign in instance variable
    //!it will give output default value pf int i thats why we use (this) keyword;

    public void setValues(int i)
    {
        //local variable
        i=i;
    }

    public void show()
    {
        System.out.println(i);
    }
}

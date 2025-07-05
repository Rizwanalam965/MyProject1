public class oopstaticvar {
    static int n;
    // Without initilizer static variable(Global variable) we can use the value in program.
    //But Local variable  without initilizer we cant use and  there is no default value
    //Static variable has default value (Null) 0 (garbage value)
    // We can also use the value one class of value to another class to call to call classname and acces operator.
    public static void main(String [] args){
        System.out.println(n);  //0
        System.out.println(oopstaticvar.n);  //0
        System.out.println(oopstatic.val);
    }
}

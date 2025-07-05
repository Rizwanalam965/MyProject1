package Variables;

public class Program10 {
    static int a=60;
    public static void main(String [] args){
        // ! Local variable and Global variable  can be same name 
        // ! But Here is work Variable shadowing
        int a=80;
        System.out.println(a); 
        System.out.println(Program10.a); //60
    }
}

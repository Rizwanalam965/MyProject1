public class classloading {
    static double d=2.2;
    static {
        System.out.println("initilize the value");
        d=20;
    }
    public static void main(String []args){
        System.out.println("value of d ="+ d);
    }
    static{
        d=5.5;
        System.out.println(d);
        d1();
    }
    public static void d1(){
        System.out.println("d1 method");
    }
}

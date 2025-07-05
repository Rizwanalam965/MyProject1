// public class test2 {
//     double b;  //Single Line Initilizer

//     // Multiline  initilizer
//     {
//         b=5.5;
//         System.out.println("initilize Successfully");
//     }
//     public static void main(String[] args) {
//         test2 t= new test2();
//         System.out.println(t.b);
//     }
// }


public class test2 {
    boolean b;  //Single Line Initilizer

    // Multiline  initilizer
    {
        System.out.println(" NON Static initilize Successfully");
        b=true;
    }

    public void d1(){
        System.out.println("d1 method");
    }
    public static void main(String[] args) {
        test2 t= new test2();
        System.out.println(t.b);
    }
}

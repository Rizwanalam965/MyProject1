package BitwiseOperator;

public class Program1 {
    public static void main(String[] args) {
        System.out.println(54|84); //118
        System.out.println(54&84); //20
        System.out.println(54^84); //98
        System.out.println(~84);   //-85
        System.out.println(~(-84)); //+83
        System.out.println(54<<2);  //216
        System.out.println(54>>2); //13
        System.out.println(-54>>2); //-14
        System.out.println(-22>>2);

    }
}

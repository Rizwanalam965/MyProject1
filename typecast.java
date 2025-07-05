public class typecast {
    public static void main(String args []){
        double d=20.12;
        int c =(int)d;
        System.out.println(c);

        int a=33;
        char b=(char)a;
        System.out.println(b);

        float f=3000.123445555534f;
        int n=(int)f;
        System.out.println(n);

        long l=90;
        float m=(float)l;
        System.out.println(m);

        // Narrowing
        
        // int p=5;
        // short y=p; //here error will generate we cant convert  directly int datatype to short ,but we can convert by using type casting.
        
        int i=5;
        short j=(short)i;
        System.out.println(j);
    }
}

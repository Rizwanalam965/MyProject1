package Stringclass;

public class Test2 {

    public static void main(String[] args) {
        String s1 = new String("program");
        String s2 = new String("program");
        String s3 = "program";
        System.out.println(s1==s2); //false
        System.out.println(s1.equals(s2)); //true
        System.out.println(s1==s3);
        System.out.println(s1.equals(s3));
    }

}

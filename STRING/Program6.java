package STRING;

import java.net.Socket;

public class Program6{
    public static void main(String[] args) {
        String s1 = "abcd";
        //codePointAt() tell about ascii value index wise
        System.out.println(s1.codePointAt( 0));
        System.out.println(s1.codePointAt(1));
        System.out.println(s1.codePointAt(2));
        System.out.println(s1.codePointAt(3));

        System.out.println("========ABCD=========");

        //codePointAt() tell about ascii value index wise
        String s2 = "ABCD";
        System.out.println(s2.codePointAt(0));
        System.out.println(s2.codePointAt(1));
        System.out.println(s2.codePointAt(2));
        System.out.println(s2.codePointAt(3));

        System.out.println("=========@#$%=========");

        String s3 = "@#$%";
        System.out.println(s3.codePointAt(0));
        System.out.println(s3.codePointAt(1));
        System.out.println(s3.codePointAt(2));
        System.out.println(s3.codePointAt(3));
        
    }
}

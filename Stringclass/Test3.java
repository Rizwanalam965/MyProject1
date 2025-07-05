package Stringclass;

public class Test3 {
    public static void main(String[] args) {
        String s1 = new String(); //create empty string

        char [] ch = {'a','p','p','l','e'};

        String  s2 = new String(ch); //apple
        String s3 =new String("apple");
        System.out.println(s2);
        System.out.println(s2==s3); //false
        System.out.println(s2.equals(s3)); //true

    }

}

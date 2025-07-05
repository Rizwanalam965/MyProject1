package STRING;

public class Program2 {
    public static void main(String[] args) {
        String s1 = "abc";
        String s2 = "abc";
        String s3 = "dabc";
        String s4 = "dAbc";
        String s5 = "da";

        System.out.println(s1.compareTo(s2)); //0
        System.out.println(s1.compareTo(s4)); //-3 means s1 first come in dictonary no swap
        System.out.println(s3.compareTo(s4)); // 32 , a=97 A=65 difference  32 swap  s4 comes first in Dictonary 
        System.out.println(s4.compareTo(s3)); //-32  no Swap s4 comes first in dictonary
    }
}

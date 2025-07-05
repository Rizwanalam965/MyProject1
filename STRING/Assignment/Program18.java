package STRING.Assignment;

public class Program18 {
    public static void main(String[] args) {
        String s1 ="java";
        String s2= "8";
        String s3=(s1+s2).intern();
        System.out.println(s3=="java8");
    }
}

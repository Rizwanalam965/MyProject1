package STRING;

public class Program7 {
    public static void main(String[] args) {
        String s1 = "MOHAN";
        String s2 = "sohan";
        String s3 = "ShReeMoHaM";

        System.out.println("Tell index at which element");
        System.out.println(s1.charAt(0));
        System.out.println(s1.charAt(1));
        
        System.out.println("conver uppercase to lower and lower to upper");
        System.out.println(s1.toLowerCase());
        System.out.println(s2.toUpperCase());
        System.out.println(s3);
        System.out.println(s3.toUpperCase());
        System.out.println(s3.toLowerCase());
    }
}

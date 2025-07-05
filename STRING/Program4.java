package STRING;

public class Program4 {
    public static void main(String[] args) {
        int x=80;
        double y=15.35;
        System.out.println(x+y); // 95.35
        String s1 = String.valueOf(x);
        String s2 = String.valueOf(y);
        System.out.println(x); //"80"
        System.out.println(s1); //"80"
        System.out.println(s2); // "15.35"
        System.out.println(s1+s2); // "8015.35"

    }
}

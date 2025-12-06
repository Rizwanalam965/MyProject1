package Wrapper;

public class Demo4 {
    public static void main(String[] args) {
        // ! Value of() , ParseInt()
        // ! Convert String Type into  Original Type data
        String s1 = "3245";
        int x = Integer.parseInt(s1);
        int y = Integer.valueOf(s1);
        System.out.println(x);
        System.out.println(y);
        System.out.println("=======================================");
        String s2 = "23.456";
        double d = Double.parseDouble(s2);
        double d1 =Double.valueOf(s2);
        System.out.println(d+10);
        System.out.println(d1+20);

        // ! NUmber Formate Exception  Because this String will not be Able to Change into Original form  because of e
        String s = "234e5";
        int a = Integer.parseInt(s);
        int b = Integer.valueOf(s);
        System.out.println(a);
    }
}

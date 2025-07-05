package Methods.inbuiltMethod;

import java.util.Random;

public class Program4 {
    public static void main(String[] args) {
        Random r1 = new Random();
        int ranNum1 = r1.nextInt();
        int ranNum2 = r1.nextInt(100);
        System.out.println(ranNum1);
        System.out.println(ranNum2);
    }
}

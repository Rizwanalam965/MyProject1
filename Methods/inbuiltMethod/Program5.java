package Methods.inbuiltMethod;

import java.util.Random;

public class Program5 {
    public static void main(String[] args) {
        int randomNumber = getRandomNumber(1000, 9999);
        System.out.println("Random Number is: " + randomNumber);
    }

    public static int getRandomNumber(int low, int high) {
        Random r1 = new Random();
        int num = low + r1.nextInt(high - low);
        return num;
    }
}

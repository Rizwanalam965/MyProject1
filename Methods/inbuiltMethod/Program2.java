package Methods.inbuiltMethod;

public class Program2 {
    public static void main(String[] args) {
        int randomNumber=getOneDigitRandomNumber();
        System.out.println(randomNumber);
    }
    public static int getOneDigitRandomNumber(){
        int randomNumber=(int)(Math.random()*10);
        return randomNumber;
    }
}

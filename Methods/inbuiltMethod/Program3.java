package Methods.inbuiltMethod;

public class Program3 {
    public static void main(String[] args) {
        int randomNumber=geRandomNumber(1000,10000);
        System.out.println("RandomNumber is "+randomNumber);
    }
    public static int geRandomNumber(int low,int high){
        int randomNumber= low+ (int) (Math.random()*(high-low));
        return randomNumber;
    }
}

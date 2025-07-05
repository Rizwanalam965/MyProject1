package Exception;

public class Interepted {
    public static void main(String[] args) {
        System.out.println("program start");
        try{
            for(int i=0; i<=10; i++){
            System.out.println("i is: "+ i);
            Thread.sleep(1000);
        }
        }
        catch(InterruptedException e){
            System.out.println("interrepted Exception");
        }
        System.out.println("main ends");
    }
}

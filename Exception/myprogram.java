package Exception;

public class myprogram {
    public static void main(String[] args) {
        try{
            System.out.println("program start");
            int res = 20/0;
            System.out.println("program ends");

        }
        catch(ArithmeticException e){
            System.out.println(e.getMessage());

        }
    }

}

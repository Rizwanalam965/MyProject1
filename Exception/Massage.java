package Exception;

public class Massage {
    public static void main(String[] args) {
        try{
            System.out.println("program Start");
            int a =10;
            int b=0;
            int result= a/b;
            System.out.println("program ends");
        }
        catch(Exception e){
            System.out.println(e.getMessage());
        }
    }
}

package Exception;

public class Main {
    public static void main(String [] args){
        String [] s = {"banana", "apple", "kivi"};
        try{
            for(int i=0; i<s.length; i++){
            String str = null;
            System.out.println(str);
            }
        }
        catch(NullPointerException e){
            System.out.println("we can perform any operation on null");
        }
        catch(ArrayIndexOutOfBoundsException p ){
            System.out.println("there is no element left");
        }
    }
}

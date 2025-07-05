package Exception;

public class myprogram2 {
    // try with multiple catch block
    public static void main(String[] args) {
        
        try{
            String  [] n ={"Apple","Orange","kivi"};
            for(int i=0; i<n.length; i++)
            {
                String s = n[i] ;
                // System.out.println(s + " "+ s.length());
            }
            }
            catch(NullPointerException e)
            {
                System.out.println("we cannot  perform any operation or null");
            }
            catch(ArrayIndexOutOfBoundsException a)
            {
                System.out.println("There is  no element  left");
            }
            catch(Exception e)
            {
                System.out.println("Something went wrong");
            }
        }

}

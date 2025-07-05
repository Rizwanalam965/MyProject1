package Exception;

public class Declarethrows {
    public static void main(String[] args) throws ArithmeticException {
        int [] n = {2,4,0,8,6};
        for(int i=0; i<n.length; i++){
            int res = n[i+1]/n[i];
            System.out.println(res);
        }
        

    }
}

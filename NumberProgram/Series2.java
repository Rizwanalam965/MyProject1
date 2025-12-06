package NumberProgram;

public class Series2 {
    public static void main(String[] args) {
        int n1=2,n2=4; int result=0;
        System.out.print(n1+" "+n2);
        while(true){
            result= n1*n2;
            if (result>256)
            break;
            System.out.print(" "+result);
            n1=n2;
            n2=result;
        }
    }
}

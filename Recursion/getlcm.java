package Recursion;

public class getlcm {
    public static void main(String[] args) {
        
    }

    public static int getlcm(int a,int b){
        int big =a>b?a:b;
        for(int i=big; ; i+=big){
            if(i%a==0 && i%b==0)
            return i;
        }
    }
}

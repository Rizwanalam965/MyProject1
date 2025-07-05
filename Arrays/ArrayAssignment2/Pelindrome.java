package Arrays.ArrayAssignment2;

public class Pelindrome {
    public static void main(String[] args) {
        int [] a= {123,121,232,343,345,12,222};
        getpelindrome(a);
    }
    public static void getpelindrome(int a []){
        for(int p: a){
            if(checkPalindrome(p)){
                System.out.println(p);
            }
        }
    }
    public static boolean checkPalindrome(int p){
        int orig=p, pal=0;
        while (p>0) {
            int rem= p%10;
            pal=pal*10+rem;
            p=p/10;
        }
        return pal==orig;
    }
}

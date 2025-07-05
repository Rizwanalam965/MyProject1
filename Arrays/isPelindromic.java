package Arrays;

public class isPelindromic {
    public static void main(String[] args) {
        int [] a = {10,20,30,20,10};
       boolean result = isPelindromic(a);
       System.out.println("is Pelindromic " + result);
    }
    public static  boolean  isPelindromic(int []a)
    {
        int lastIndex = a.length-1;
        for(int i =0; i<a.length/2; i++)
        {
            if(a[i] != a[lastIndex-i]){
            return false;
        }
        }
        return true;
    }
}

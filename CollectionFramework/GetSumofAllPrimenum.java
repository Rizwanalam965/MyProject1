package CollectionFramework;

import java.util.List;

public class GetSumofAllPrimenum {
    public static void main(String[] args) {
        List<Integer> l1 = List.of(12,34,56,43,5,7,11);
        int sum=0;
        for(int p:l1){
            if(isPrime(p)){
                System.out.println(p);
                sum=sum+p;
            }
        }
        System.out.println("Total sum of prime is :"+ sum);
        
    }
    public static boolean isPrime(int  n)
    {
        if(n<2)
        return false;
        else if(n==2)
        return true;
        else if(n%2==0)
        return false;
        for(int i=3; i<n/2; i+=2)
        {
            if(n%i==0)
            return false;
        }
        return true;
    }
}

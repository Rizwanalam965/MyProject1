package CollectionFramework;

import java.util.List;

public class PrintAllprimenAndCount {
    public static void main(String[] args) {
        List<Integer> l1 = List.of(12,34,56,43,5,7,11);
        int count=0;
        for(int p:l1){
            if(isPrime(p)){
                System.out.println(p);
            count++;
            }
        }
        System.out.println("Total count is :"+ count);
        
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

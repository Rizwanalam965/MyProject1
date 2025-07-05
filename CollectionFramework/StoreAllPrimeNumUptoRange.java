package CollectionFramework;
import java.util.*;

public class StoreAllPrimeNumUptoRange {
    public static void main(String[] args) {
        List <Integer>  l1 = List.of(5,7,8,11,12,14,15);
        System.out.println("Enter the range");
        Scanner sc = new Scanner(System.in);
        int range =sc.nextInt();
        List <Integer> primes = new ArrayList() ;
            int sum =0;
            for(int i=2; i<=range; i++)
            {
                if (isPrimes(i)) {
                    primes.add(i);
                    sum=sum+i;
                }
            }
            System.out.println("All prime number in Range is : "+primes);
            System.out.println("All prime number size is : "+primes.size());
            System.out.println("Sum of All prime number is : "+sum);


    }
    public static boolean isPrimes(int n)
    {
        if (n<2)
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

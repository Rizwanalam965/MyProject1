package Arrays;

public class isPrime {
    public static void main(String[] args) 
    {
        int [] a = {7,4,3,40,50,5,2};
        int count =0;
        for(int n :a)
        {
            if(isPrime(n))
            {
                System.out.print(n+ " ");
                count++;
            }
        }
        System.out.println("Total count is "+ count);
    }
    public static boolean isPrime(int n)
    {
        if(n<2)
        return false;
        if(n%2==0)
        return false;
        if(n==2)
        return true;
        for(int i=3; i*i==n; i+=2)
        {
            if(n%i==0)
            return false;
        }
        return true;

    }
}

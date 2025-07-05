package Arrays;

public class sumofisPrime {
    public static void main(String[] args) {
        int [] a = {4,5,6,7,3,1};
        int sum =0;
        for(int n:a)
        {
            if(sumofisPrime(n))
            sum = sum+n;


        }
        System.out.println("sum"+ sum);

    }
    public static boolean sumofisPrime(int n)
    {
        if(n<2)
        return false;
        if(n==2)
        return true;
        if(n%2==0)
        return false;
        for(int i = 3; i*i==n; i+=2)
        {
            if(n%i==0)
            return false;
        }
        return true;

    }
}

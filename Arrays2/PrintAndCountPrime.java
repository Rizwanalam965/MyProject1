package Arrays2;

import Arrays.sumofisPrime;

public class PrintAndCountPrime {
    public static void main(String[] args) {
        int [] n= {2,3,4,5,6,7,8};
        int count =0;
        for(int x:n)
        if(isPrime(x)){
            System.out.println(x);
            count++;
        }
        System.out.println("The Total Prime NUmber in Array is :"+ count);
    }

    public static boolean isPrime(int  n){
        if(n<=1)
        return false;
        if(n==2 || n==3)
        return true;
        if(n%2==0)
        return false;
        for(int i=3; i*i<n; i+=2){
            if(n%i==0)
            return false;
        }
        return true;

    }
}

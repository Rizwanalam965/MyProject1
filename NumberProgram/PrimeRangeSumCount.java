package NumberProgram;

import java.util.Scanner;

public class PrimeRangeSumCount
{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the range: ");
        int range = sc.nextInt();
        int count = 0, sum = 0;
        for (int i = 2; i<=range; i++) {
            if(isPrime(i)){
                count++;
                sum+=i;
                System.out.print("\n"+i+" is prime Number");
            }
        }
        if(isPrime(sum)){
            System.out.println("\n"+sum + " Total Sum of All is Also prime Number");
        }
        else{
            System.out.println("\n"+sum +" Total Sum of All is Not prime Number");
            }
    }

    public static boolean isPrime(int n) {
        if (n < 2)
            return false;
        else if (n == 2 || n == 3)
            return true;
        else if (n % 2 == 0)
            return false;
        for (int i = 3; i * i <= n; i += 2) {
            if (n % i == 0)
                return false;
        }
        return true;
    }
    }


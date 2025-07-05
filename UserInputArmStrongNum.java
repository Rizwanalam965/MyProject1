import java.util.Scanner;

import Arrays.sumofisPrime;

public class UserInputArmStrongNum {
    public static void main(String[] args) {
        int n;
        int r;
        int sum=0;
        int temp;
        System.out.println("Enter the number");
        Scanner sc = new Scanner(System.in);
        n = sc.nextInt();
        temp=n;
        while(n>0){
            r=n%10;
            sum=sum+r*r*r;
            n = n/10;
        }
        if(temp==sum){
            System.out.println(sum +" is ArmStrong number");
        }
        else
        System.out.println(sum + "is not ArmStrong number");

}


}

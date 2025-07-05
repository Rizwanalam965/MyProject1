public class ArmStrongNumber {
    public static void main(String[] args) {
        int n =150;
        int temp=n;
        int r;
        int sum =0;

        while (n>0) {
            r=n%10;
            sum=sum+r*r*r;
            n=n/10;

        }
        if(temp==sum)
        System.out.println(sum +" is Arm Strong number" );
        else
        System.out.println(sum + " is not Arm Strong number");
    }
}

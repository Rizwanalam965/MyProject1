package Arrays2;

public class Program6 {
    public static void main(String[] args) {
        int [] a ={80,80,80,80,80,80,80};
        biggestAndSecondBiggest(a);
        // for(int x:a)
        // System.out.println(x);
    }
    public static void biggestAndSecondBiggest(int [] a){
        int biggest= a[0]; int secondBiggest=Integer.MIN_VALUE;
        for(int i=0;i<a.length; i++){
            if(a[i]>biggest){
                secondBiggest=biggest;
                biggest=a[i];
            }
            else if(a[i]>secondBiggest && a[i]!=biggest){
                secondBiggest=a[i];
            }
        }
        System.out.println("Biggest is :"+ biggest);
        if(secondBiggest!=Integer.MIN_VALUE)
        System.out.println("SecondBiggest is :"+ secondBiggest);
        else
        System.out.println("Second Biggest Does Not Exist");
    }
}

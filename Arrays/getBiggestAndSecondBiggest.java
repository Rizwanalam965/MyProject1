package Arrays;

public class getBiggestAndSecondBiggest {
    public static void main(String[] args) {
        int  a [] = {80,80,43,80,65,38,63,58,90};
        getBiggestAndSecondBiggest(a);
        // for(int x: a)
        // System.out.print(x + " ");

    }
    public static void getBiggestAndSecondBiggest(int []a){
        int biggest = a[0],secondBiggest =Integer.MIN_VALUE;
        for(int i=0; i<a.length; i++)
        {
            if(a[i]>biggest){
                secondBiggest=biggest;
                biggest=a[i];
            }
            else if(a[i]>secondBiggest && a[i]!=biggest)
            {
                secondBiggest= a[i];
            }
        }
        System.out.println("Biggest is :"+biggest);
        if(secondBiggest!=Integer.MIN_VALUE)
        System.out.println("secondBiggest"+secondBiggest);
        else
        System.out.println("secondBiggest is does not exist");
    }
}

package Arrays.BiggestAndSecondAndKth;

public class Biggest {
    public static void main(String[] args) {
        int [] a= {3,6,5,4,3,2,5,6};
        BiggestAndSecondBiggest(a);
        for(int x:a)
        System.out.print(x+" ");
    }
    public static void BiggestAndSecondBiggest(int [] a){
        int max=a[0];
        for(int x:a)
        if(x>max)
        max=x;
        int [] freq = new int[max+1];
        for(int i=0; i<a.length; i++){
            freq[a[i]]++;
            System.out.println(a[i]+" is "+freq[i] +"times");
        }
    }
}

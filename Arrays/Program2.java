package Arrays;

public class Program2 {
    public static void main(String[] args) {
        int [] a = {10,20,40,60,50,30};
        int big= a[0], small=a[0]; 
        int diff;
        for(int i=0; i<a.length; i++){
            if(a[i]>big)
            big=a[i];
            if(a[i]< small)
            small= a[i];
        }
        System.out.println("big is "+ big);
        System.out.println("small is "+small);
        diff= big-small;
        System.out.println(diff);
    }
}

package Arrays;

public class Frequency {
    public static void main(String[] args) {
        // !To Find This Frequency  Method is 2
        int [] a={12,10,23,12,30,10,12};
        frequency(a);
        }
    public static void frequency(int [] a){
        int n= a.length-1;
        for(int i=0; i<=n; i++){
            int count=1;
            for(int j=i+1; j<n; j++){
                if(a[i]==a[j]){
                    count ++;
                    a[j]=a[n];
                    n--;
                    j--;
                }
            }
            System.out.println(a[i]+" Element is "+count +" times");
        }
        
    }
}

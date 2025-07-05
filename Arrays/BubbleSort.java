package Arrays;

public class BubbleSort {
    public static void main(String[] args) {
        int [] a= {50,40,30,20,10,8,50};
        bubbleSort(a);
        for(int x:a)
        System.out.print(x+" ");
    }
    public static void bubbleSort(int [] a){
        int n = a.length; int temp=0;
        for(int i=0;i<n-1;i++){
            int count=0;
            for(int j=0; j<n-1-i; j++){
                if(a[j]>a[j+1]){
                    temp = a[j];
                    a[j]=a[j+1];
                    a[j+1]=temp;
                    count++;
                }
            }
            if(count==0)
            return;
        }
    }
}

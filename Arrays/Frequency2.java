package Arrays;

public class Frequency2 {
    public static void main(String[] args) {
        // !To Find This Frequency  Method is 3
        int [] a = {12,23,30,12,23,30,40,50};
        
        }
    public static void getFrequency(int []a){
        int max=a[0] , min=a[0];
        for(int x:a){
            if(x>max){
                max=x;
            }
            if(x<min){
                min=x;
            }
        }
        int [] freq = new int[max-min+1];
        for(int i=0;i<a.length;i++){
            
        }
    }

}

package Arrays.ArrayAssignment2;

public class FrequencyUniqueAtOnce33 {
public static void main(String[] args) {
        int [] a= {10,12,13,10,20,13,50,99,100,100};
        getFrequency(a);
    }
    public static void getFrequency(int [] a){
        int [] freq = new int [101];
        for(int i=0; i<a.length;i++){
            freq[a[i]]++;
        }
        for(int i=0; i<freq.length; i++){
            if(freq[i]==1){
                System.out.println(i+ " is " +freq[i]+" times ");
                break;
            }
        }
    }
}

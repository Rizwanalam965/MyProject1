package Arrays.ArrayAssignment2;

public class PrintLasgestStr3 {
    public static void main(String[] args) {
        String [] s = {"ab","abc","abcd","aed","ertty","a"};
        getEvenChar(s);
    }
    public static void getEvenChar(String [] s){
        String largest=s[0], smallest=s[0];
        for(int i = 0;i<s.length;i++){
            if(s[i].length()>largest.length()){
                largest=s[i];
            }
            if(s[i].length()<smallest.length()){
                smallest=s[i];
            }
        }
        System.out.println("largest is :"+largest);
        System.out.println("smallest is :"+smallest);
    }
}

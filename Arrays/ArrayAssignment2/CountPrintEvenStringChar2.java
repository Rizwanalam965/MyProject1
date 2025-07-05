package Arrays.ArrayAssignment2;

public class CountPrintEvenStringChar2 {
    public static void main(String[] args) {
        String [] s = {"ab","abc","abcd","aed","ertty","a"};
        getEvenChar(s);
    }
    public static void getEvenChar(String [] s){
        int count=0;
        for(int i = 0;i<s.length;i++){
            if(s[i].length()%2==0){
                System.out.println(s[i]);
                count++;
            }
        }
        System.out.println("count is :"+ count);
    }
}

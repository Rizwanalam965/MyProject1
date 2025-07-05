package practiceArray;

public class Program1 {
    public static void main(String[] args) {
        String [] s = {"abc","xyz", "poiu","lm", "asdfg"};
        String big = s[0];
        String small = s[0];
        for(int i=0; i<s.length; i++){
            if(s[i].length()>big.length()){
                big= s[i];
            }
            if(s[i].length() < small.length()){
                small=s[i];
            }
        }
        System.out.println("The biggest String is :"+ big);
        System.out.println("The smallest String is :"+ small);
    }
}

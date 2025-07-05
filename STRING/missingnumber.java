package STRING;

public class missingnumber {
    public static void main(String[] args) {
        String s1 = "13476";
        System.out.println(getMissingnumber(s1));

    }

    public static int  getMissingnumber(String s){
        int n=s.length();
        int sum =0;
        for(int i=0 ;i<s.length(); i++){
            sum =sum+s.charAt(i)-48;

        }
        return((n+1)*(n+2)/2)-sum;
    }
}

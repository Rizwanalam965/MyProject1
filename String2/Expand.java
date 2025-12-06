package String2;

public class Expand {
    public static void main(String[] args) {
        String s = "A4B3C2";
        String res = expand(s);
        System.out.println(s + " is ======> "+ res);
    }
    public static String expand(String s){
        String res="";
        for(int i=0;i<s.length();i++){
            char c = s.charAt(i);
            if(c>=49 && c<=57){
                for(int j=1;j<=c-48; j++){
                    res = res+s.charAt(i-1);
                }
            }
        }
        return res;
    }

}

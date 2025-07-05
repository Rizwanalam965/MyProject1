package String2;

public class Substring {
    public static void main(String[] args) {
        String s1="abc";
        generateSubStr(s1);
        
    }
    public static void generateSubStr(String s){
        int n= s.length();
        for(int i=0;i<n;i++){
            for(int j=i+1;j<=n;j++){
                System.out.println(s.substring(i,j));
            }
        }
    }
}

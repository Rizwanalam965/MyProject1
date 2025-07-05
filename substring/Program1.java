package substring;

public class Program1 {
    public static void main(String[] args) {
        String s1="mustak";
        int n = s1.length();
        for(int i=0;i<n;i++){
            for(int j=i+1; j<=n;j++){
                System.out.println(s1.substring(i,j));
            }
        }
    }
}

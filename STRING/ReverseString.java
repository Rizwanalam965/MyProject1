package STRING;

public class ReverseString {
    public static void main(String[] args) {
        String s1 = "Mohan";

        String rev = "";
        for(int i=s1.length()-1; i>=0; i--)
        {
            rev = rev+s1.charAt(i);
        }
        System.out.println(rev);

        System.out.println("Another method......");

        String s2 = "Sohan";
        String revrse = "";
        for(int i=0; i<s2.length(); i++)
        {
           revrse= s2.charAt(i)+revrse;
        }
        System.out.println(revrse);
        
    }

   
}

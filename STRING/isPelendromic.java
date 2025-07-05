package STRING;

public class isPelendromic {
    public static void main(String[] args) {
        String s1 = "Madam";
       String s2 =s1.toLowerCase();

        System.out.println(isPelendromic(s2));

    }
    public static boolean isPelendromic(String s2)
    {
        
        int start = 0, end = s2.length()-1;
        while(start<end)
        {
            
            if(s2.charAt(start)!= s2.charAt(end))
            return false;
            start++; end--;
        }
        return true;
    }
}

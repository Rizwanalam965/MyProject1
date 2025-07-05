package STRING;

public class isPelindromewithreverse {
    public static void main(String[] args) {
        String s1 = "Madam";
        System.out.println(isPelendrom(s1));
    }

    public static boolean isPelendrom(String s1)
    {
        String rev = "";
        for(int i=0 ; i<s1.length(); i++)
        {
            rev = s1.charAt(i)+rev;
        }
        return s1.equalsIgnoreCase(rev);
    }
}

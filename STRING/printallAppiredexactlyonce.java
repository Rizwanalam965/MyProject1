package STRING;

public class printallAppiredexactlyonce {
    public static void main(String[] args) {
        String s= "abdabADey";
        // removeDuplicate(s);

    }

    public static String  removeDuplicate(String s)
    {
        
        int [] freq = new int[26];
        String unique = "";
        for(int i=0; i<s.length(); i++)
        {
            char c = s.charAt(i);
            if(c>=65 && c<=90)
            freq[c-65]++;
            else if(c>=97 && c<=122)
            freq[c-97]++;
        }
        for(int i=0 ; i<freq.length; i++){
            if(freq[i]>0)
            System.out.print((char)(i+97)+"is"+freq[i]+ "times");
        }
        return s;
    }
}

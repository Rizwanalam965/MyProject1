package STRING;

public class CountAllVowelstr {
    public static void main(String[] args) {
        String s1 = "abcerttiklowuka";
        int count =0;
        for(int i=0; i<s1.length(); i++)
        {
            int c = s1.charAt(i);
            // if(c==a || c==e ||c==i || c==o || c==u)2.
            
            count++;
        }
        System.out.println(count);
    }
}


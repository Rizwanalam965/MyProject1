package STRING;

public class getWordCount {
    public static void main(String[] args) {
        String s = "Mohan  is   here   and  there";

        int s1=getWordCount(s);

        System.out.println(s1);
    }

    public static int  getWordCount(String s){

        int count =0;
        for(int i=0; i<s.length(); i++)
        {
           char c = s.charAt(i);
           if(i==0 && c!=' ' ||c!= ' '&& s.charAt(i-1) == ' ')
           count++;
        }
        return count;
    }
}

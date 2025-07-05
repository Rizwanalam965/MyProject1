package String2;

public class WordPrint7 {
    public static void main(String[] args) {
        String s = "  Mohan is here  ";
        wordPrint(s);
    }

    public static void wordPrint(String s) {
        StringBuffer word = new StringBuffer();
        for(int i=0;i<s.length(); i++){
            char c = s.charAt(i);
            if(c !=' ')
            word= word.append(c);
            if((c==' ' || i==s.length()-1)&&!word.toString().isBlank()){
                System.out.println(word.reverse());
                word =word.delete(0, word.length());
            }
        }
    }
}

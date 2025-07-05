package String2;

public class WordPrint3 {
    public static void main(String[] args) {
        String s = "  Mohan is here  and there";
        wordPrint(s);
    }

    public static void wordPrint(String s) {
        StringBuffer word = new StringBuffer();
        for(int i=0;i<s.length(); i++){
            char c = s.charAt(i);
            if(c !=' ')
            word= word.append(c);
            if((c==' ' || i==s.length()-1)&&!word.toString().isBlank()){
                System.out.println(word);
                word =word.delete(0, word.length());
            }
        }
    }
}
